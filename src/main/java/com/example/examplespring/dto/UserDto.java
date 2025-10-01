package com.example.examplespring.dto;

import com.example.examplespring.entities.UserEntity;
import com.example.examplespring.types.UserRole;
import org.apache.catalina.User;

import java.util.UUID;


public class UserDto {

    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String email;
    private String rol;

    public String firstName() {
        return firstName;
    }

    public String lastName() {
        return lastName;
    }

    public String username() {
        return username;
    }

    public String password() {
        return password;
    }

    public String email() {
        return email;
    }

    public String rol() {
        return rol;
    }

    private UserDto() {}

    public static UserEntity toModel(UserDto userDto){
        UserRole role = UserRole.valueOf(userDto.rol);
        return new UserEntity(UUID.randomUUID(), userDto.firstName(), userDto.lastName(), userDto.username(), userDto.password(), userDto.email(), role);
    }
    public static UserDto toDto(){
        return new UserDto();
    }
}
