package com.example.Bearerjwt.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Bearerjwt.Model.UserEntity;
import com.example.Bearerjwt.Security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {
    
    @Autowired
    private AuthenticationManager authManager;

 @Autowired
    JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<Map<String,String>> login(@RequestBody UserEntity userEntity){
try{
        //Authenticate the User
       Authentication authentication= authManager
        .authenticate(new UsernamePasswordAuthenticationToken(userEntity.getName(), userEntity.getPassword()));

       UserDetails userDetails=(UserDetails) authentication.getPrincipal();


      String token= jwtUtil.GenerateToken(userDetails);

      return ResponseEntity.ok(Map.of("token",token));
}
catch(Exception e){
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error","invalid username or password"));
}

    }
}
