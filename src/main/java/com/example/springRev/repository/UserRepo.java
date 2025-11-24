package com.example.springRev.repository;

import com.example.springRev.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepo extends JpaRepository<UserModel, UUID> {

    public UserModel getUserByEmail(String email);
}
