package com.example.examplespring.entities;


import com.example.examplespring.types.UserRole;
import lombok.*;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
public class UserEntity {
    private UUID id;
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String email;
    private UserRole role;

    public UserEntity(String firstName, String lastName, String username, String password, String email, UserRole role) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
    }
}
