package com.example.springRev.service;

import com.example.springRev.DTOs.LoginDTO;
import com.example.springRev.DTOs.SignUpResponseDTO;
import com.example.springRev.model.UserModel;

import java.util.UUID;

public interface UserService {

    public SignUpResponseDTO signUp(UserModel userModel);

    public SignUpResponseDTO getUser(UUID id);
    public UserModel getUserByEmail(String email);
    public String logIn(LoginDTO loginDTO);

}
