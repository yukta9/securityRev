package com.example.springRev.controller;


import com.example.springRev.DTOs.SignUpResponseDTO;
import com.example.springRev.model.UserModel;
import com.example.springRev.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;
    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable("id") String id){
        SignUpResponseDTO sign = userService.getUser(UUID.fromString(id));
        return ResponseEntity.ok(sign);
    }
}
