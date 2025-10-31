package com.mathyas.apirest.controllers;

import com.mathyas.apirest.dto.user.CreateUserRequest;
import com.mathyas.apirest.dto.user.UserResponse;
import com.mathyas.apirest.dto.user.UpdateUserRequest;
import com.mathyas.apirest.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    //esto es para crear un usuario recibe un request body desde el frontend
    //    @PostMapping
    //    public ResponseEntity<UserResponse> create(@RequestBody CreateUserRequest request)
    //    {
    //        UserResponse user = userService.create(request);
    //        return ResponseEntity.ok(user);
    //    }

    //esto es para obtener un usuario por su id
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id){
      try {
          UserResponse response = userService.findById(id);//el valor que devuelve es un CreateUserResponse
          return ResponseEntity.ok(response);
      } catch (RuntimeException e) {
          return ResponseEntity
                  .status(HttpStatus.NOT_FOUND)
                  .body(Map.of("message", e.getMessage(),
                          "statusCode", HttpStatus.NOT_FOUND.value()
                  ));
      }
    }

    //esto es para obtener un usuario por su id
    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @ModelAttribute UpdateUserRequest request){
        try {
            UserResponse response = userService.updateWithImage(id,request);//el valor que devuelve es un CreateUserResponse
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", e.getMessage(),
                            "statusCode", HttpStatus.NOT_FOUND.value()
                    ));
        }
    }


}
