package com.example.Bearerjwt.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Bearerjwt.Model.UserEntity;
import com.example.Bearerjwt.Repository.UserRepo;


@Service
public class UserService {


    @Autowired
    UserRepo userRepo;


    @Autowired
    PasswordEncoder passwordEncoder;

    public UserEntity adddata(UserEntity user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepo.save(user);
    }

    public List<UserEntity> showall() {
      return userRepo.findAll();
    }
    
}
