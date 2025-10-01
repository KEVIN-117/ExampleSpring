package com.example.examplespring.services;

import com.example.examplespring.dataSorrce.DataBase;
import com.example.examplespring.entities.UserEntity;
import com.example.examplespring.types.BaseCrud;
import com.example.examplespring.types.UserRole;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UserService implements BaseCrud<UserEntity, UUID> {
    private final String SOURCE = "users";
    private final DataBase<UserEntity> dataBase;
    List<UserEntity> users;
    public UserService(DataBase<UserEntity> dataBase) {
        this.dataBase = dataBase;
        this.users = new ArrayList<>();
        seedUsers();
    }

    @Override
    public UserEntity save(UserEntity entity) {
        UserEntity savedUserEntity = new UserEntity(entity.getFirstName(), entity.getLastName(), entity.getUsername(), entity.getPassword(), entity.getEmail(), entity.getRole());
        savedUserEntity.setId(UUID.randomUUID());
        this.users.add(savedUserEntity);
        return savedUserEntity;
    }

    @Override
    public Iterable<UserEntity> findAll() {
        return this.users;
    }

    @Override
    public void deleteById(UUID uuid) {
        this.users.removeIf(u -> u.getId().equals(uuid));
    }

    @Override
    public UserEntity findById(UUID uuid) {
        return this.users.stream().filter(u -> u.getId().equals(uuid)).findFirst().orElse(null);
    }

    @Override
    public UserEntity update(UserEntity entity, UUID uuid) {
        return null;
    }

    private void seedUsers(){
        this.users.add(new UserEntity(UUID.randomUUID(), "John", "Doe", "johndoe", "password123", "john.doe.@example.com", UserRole.GUEST));
        this.users.add(new UserEntity(UUID.randomUUID(), "Jane", "Smith", "janesmith", "securepass", "jane.smith@example.com", UserRole.USER));
    }
}
