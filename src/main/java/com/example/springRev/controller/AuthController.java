package com.example.springRev.controller;


import com.example.springRev.DTOs.LoginDTO;
import com.example.springRev.DTOs.SignUpResponseDTO;
import com.example.springRev.model.UserModel;
import com.example.springRev.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    UserService userService;
    @PostMapping("/sign-up")
    public ResponseEntity<?> signUp(@RequestBody UserModel userModel){
        SignUpResponseDTO sign = userService.signUp(userModel);
        return ResponseEntity.ok(sign);
    }


    @PostMapping("/login")
    public ResponseEntity<?> logIn(@RequestBody LoginDTO loginDTO){
        String token = userService.logIn(loginDTO);
        return ResponseEntity.ok(token);
    }
}
