package com.example.Bearerjwt.Service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.Bearerjwt.Model.UserEntity;
import com.example.Bearerjwt.Repository.UserRepo;

@Service
public class CustomUserDetailsService implements UserDetailsService{


       @Autowired
    UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String name) throws UsernameNotFoundException {
    
//fetch user from db
UserEntity user=userRepo.findByName(name)
.orElseThrow(()->new UsernameNotFoundException("user not found"));

return new User(user.getName(), user.getPassword(),Collections.singleton(new SimpleGrantedAuthority("USER_ROLE")));


    }
    
}
