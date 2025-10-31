package com.mathyas.apirest.controllers;

import com.mathyas.apirest.dto.user.CreateUserRequest;
import com.mathyas.apirest.dto.user.UserResponse;
import com.mathyas.apirest.dto.user.LoginRequest;
import com.mathyas.apirest.dto.user.LoginResponse;
import com.mathyas.apirest.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    //esto es para crear un usuario recibe un request body desde el frontend
    @PostMapping(value = "/register")
    public ResponseEntity<?> create(@RequestBody CreateUserRequest request)
    {
        try {
            LoginResponse user = userService.create(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(user);
        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", e.getMessage(),
                            "statusCode", HttpStatus.BAD_REQUEST.value()
                    ));
        }
    }
    //esto es para loguear un usuario
    @PostMapping(value = "/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request)
    {
        try {
            LoginResponse response = userService.login(request);//el servicio devuelve el token y el usuario utilizamos funcion login del servicio
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", e.getMessage(),
                            "statusCode", HttpStatus.UNAUTHORIZED.value()
                    ));
        }
    }

}
