package com.example.springRev.service.impl;

import com.example.springRev.DTOs.LoginDTO;
import com.example.springRev.DTOs.SignUpResponseDTO;
import com.example.springRev.model.UserModel;
import com.example.springRev.repository.UserRepo;
import com.example.springRev.security.JWTutils;
import com.example.springRev.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService_impl implements UserService {
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    UserRepo userRepo;
    @Autowired
    JWTutils jwTutils;
    @Override
    public SignUpResponseDTO signUp(UserModel userModel) {
        UserModel userModel1 = new UserModel();
        userModel1.setEmail(userModel.getEmail());
        userModel1.setIs_active(userModel.isIs_active());
        userModel1.setPassword(passwordEncoder.encode(userModel.getPassword()));
        userRepo.save(userModel1);
        SignUpResponseDTO sign = new SignUpResponseDTO(userModel1.getId().toString(), userModel1.getEmail(), userModel1.isIs_active());
        return sign;
    }

    @Override
    public SignUpResponseDTO getUser(UUID id){
        UserModel userModel = userRepo.findById(id).orElseThrow(() -> new RuntimeException());
        SignUpResponseDTO sign = new SignUpResponseDTO(userModel.getId().toString(), userModel.getEmail(), userModel.isIs_active());
        return sign;
    }

    @Override
    public UserModel getUserByEmail(String email){
        UserModel userModel = userRepo.getUserByEmail(email);
        return userModel;
    };

    @Override
    public String logIn(LoginDTO loginDTO){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDTO.getEmail(), loginDTO.getPassword()));
        return jwTutils.buildToken(loginDTO);
    };
}
