package com.example.examplespring.controller;

import com.example.examplespring.dto.UserDto;
import com.example.examplespring.entities.UserEntity;
import com.example.examplespring.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UsersController {

    private final UserService userService;

    public UsersController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<?> getUsers() {
        return ResponseEntity.ok().body(this.userService.findAll());
    }
    // http://localhost:8080/users/getById?id=bf8d3ec6-544e-4685-a983-29b9789f8212
    @GetMapping("/getById")
    public ResponseEntity<?> getUserById(@RequestParam UUID id) {
        return ResponseEntity.ok().body(this.userService.findById(id));
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody String value) {
        //UserEntity userEntity = UserDto.toModel(userDto);
        return ResponseEntity.ok().body(value);//this.userService.save(userEntity));
    }
}
