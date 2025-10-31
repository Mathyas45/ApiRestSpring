package com.mathyas.apirest.services;

import com.mathyas.apirest.dto.role.RoleDTO;
import com.mathyas.apirest.dto.user.*;
import com.mathyas.apirest.dto.user.mapper.UserMapper;
import com.mathyas.apirest.models.Role;
import com.mathyas.apirest.models.User;
import com.mathyas.apirest.models.UserHasRoles;
import com.mathyas.apirest.repositories.RoleRepository;
import com.mathyas.apirest.repositories.UserHasRolesRepository;
import com.mathyas.apirest.repositories.UserRepository;
import com.mathyas.apirest.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
public class UserService {
    @Autowired //Inyecta una instancia de UserRepository
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserHasRolesRepository userHasRolesRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserMapper userMapper;

    @Transactional
    public LoginResponse create(CreateUserRequest request){
        if(userRepository.existsByEmail(request.email)){
            throw new RuntimeException("Email already exists");
        }
        User user = new User();
        user.setName(request.name);
        user.setLastName(request.lastName);
        user.setEmail(request.email);
        user.setPhone(request.phone);
        //imprimir el password sin encriptar
//        System.out.println("Password sin encriptar: " + request.password);
        String encrypterPassword = passwordEncoder.encode(request.password);

        user.setPassword(encrypterPassword);

        User savedUser =  userRepository.save(user);
        Role clientRole = roleRepository.findById("CLIENT").orElseThrow(() -> new RuntimeException("Role not found"));//busca el rol CLIENT
        //aca se crea la relacion entre el usuario y el rol guardando la clave compuesta
        UserHasRoles userHasRoles = new UserHasRoles(savedUser, clientRole);
        userHasRolesRepository.save(userHasRoles);

        List<Role> roles = roleRepository.findAllByUserHasRoles_User_Id(savedUser.getId()); //busca todos los roles que pertenecen a un usuario en la funcion findAllByUserHasRoles_User_Id
        LoginResponse response = new LoginResponse(); //se crea un response que contiene el token y el usuario logueado
        String token = jwtUtil.generateToken(user);
        response.setToken("Bearer " + token);//se le antepone Bearer al token para que el frontend lo envie en el header de autorizacion
        response.setUser(userMapper.toCreateUserResponse(user, roles)); //se mapea el usuario y sus roles a un CreateUserResponse, setUser es el metodo que setea el usuario en el response

        return response;

    }
    //Esta parte es para loguear un usuario
    @Transactional
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new RuntimeException("usuario no encontrado"));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Contraseña inválida");
        }
        String token = jwtUtil.generateToken(user);

        //esta parte es para traer los roles del usuario y devolverlos en el response
        List<Role> roles = roleRepository.findAllByUserHasRoles_User_Id(user.getId()); //busca todos los roles que pertenecen a un usuario en la funcion findAllByUserHasRoles_User_Id

        List<RoleDTO> roleDTOS = roles.stream().map(role -> new RoleDTO(role.getId(), role.getName(), role.getImage(),role.getRoute())).toList();//convierte la lista de roles en una lista de roleDTO

        LoginResponse response = new LoginResponse(); //se crea un response que contiene el token y el usuario logueado
        response.setToken("Bearer " + token);//se le antepone Bearer al token para que el frontend lo envie en el header de autorizacion
        response.setUser(userMapper.toCreateUserResponse(user, roles)); //se mapea el usuario y sus roles a un CreateUserResponse, setUser es el metodo que setea el usuario en el response

        return response;
    }

    //esta parte es para buscar un usuario por su id y devolver sus datos junto con sus roles
    @Transactional
    public UserResponse findById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("usuario no encontrado"));
        List<Role> roles = roleRepository.findAllByUserHasRoles_User_Id(user.getId()); //busca todos los roles que pertenecen a un usuario en la funcion findAllByUserHasRoles_User_Id
        return userMapper.toCreateUserResponse(user, roles);
    }

    //esta parte es para actualizar un usuario
    @Transactional
    public UserResponse updateWithImage(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("usuario no encontrado"));

        if(request.getName() != null) {
            user.setName(request.getName());//lo que se hace es cambiar el nombre del usuario por el que viene en el request
        }
        if(request.getLastName() != null) {
            user.setLastName(request.getLastName());
        }
        if(request.getPhone() != null) {
            user.setPhone(request.getPhone());
        }
        if(request.getFile() != null && !request.getFile().isEmpty()) {
            try {
                String uploadDir = "uploads/user/"; // Directorio donde se guardarán las imágenes
                String fileName = request.getFile().getOriginalFilename();// Nombre original del archivo
                String filePath = Paths.get(uploadDir, fileName).toString();// Ruta completa del archivo

                Files.createDirectories(Paths.get(uploadDir)); // Crea el directorio si no existe
                Files.copy(request.getFile().getInputStream(), Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING); // Guarda el archivo en el sistema de archivos local
                user.setImage("/"+filePath.replace("\\", "/")); // Guarda la ruta de la imagen en la base de datos
            } catch (Exception e) {
                throw new RuntimeException("Error al convertir la imagen a base64");

            }
        }
        User updatedUser = userRepository.save(user);//se guarda el usuario actualizado en la base de datos

        List<Role> roles = roleRepository.findAllByUserHasRoles_User_Id(user.getId()); //busca todos los roles que pertenecen a un usuario en la funcion findAllByUserHasRoles_User_Id

        return userMapper.toCreateUserResponse(updatedUser, roles);
    }


}