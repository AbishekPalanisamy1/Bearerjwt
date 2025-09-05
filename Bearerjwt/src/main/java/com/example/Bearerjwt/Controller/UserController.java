package com.example.Bearerjwt.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Bearerjwt.Model.UserEntity;
import com.example.Bearerjwt.Service.UserService;

@RestController
public class UserController {
    
@Autowired
    UserService userService;


    @GetMapping("/Home")
    public String home(){
        return "Login successfully";
    }

    @GetMapping("/api/users")
    public List<UserEntity> showall(){
        return userService.showall();
    }

    @PostMapping("/api/users")
    public UserEntity adddata(@RequestBody UserEntity user){
        return userService.adddata(user);
    }
}
