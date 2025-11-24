package com.example.springRev.service.impl;

import com.example.springRev.model.SecurityModel;
import com.example.springRev.model.UserModel;
import com.example.springRev.repository.UserRepo;
import com.example.springRev.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class SecurityService_impl implements UserDetailsService {

    @Autowired
    UserRepo userRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserModel userModel = userRepo.getUserByEmail(username);
        return new SecurityModel(userModel);
    }
}
