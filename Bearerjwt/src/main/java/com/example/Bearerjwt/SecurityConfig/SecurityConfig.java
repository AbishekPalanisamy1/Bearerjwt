package com.example.Bearerjwt.SecurityConfig;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.Bearerjwt.Security.JwtFilter;
import com.example.Bearerjwt.Service.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

@Autowired
JwtFilter jwtFilter;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{

        http.authorizeHttpRequests(auth->
        
        
        auth
        .requestMatchers(HttpMethod.POST,"/auth/users").permitAll()
        .requestMatchers("/api/users/**").authenticated()
       // .requestMatchers("/").permitAll()
        .anyRequest().permitAll()
        
    
       // .requestMatchers("/").permitAll()  -->localhost:8080 containe the default page
        
        )
        .formLogin(form->form.permitAll().defaultSuccessUrl("/Home"))
        .csrf(csrf->csrf.disable())
        .sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class)
        ;
     return http.build();
        
    }

@Bean
public PasswordEncoder passwordEncoder(){
    return new BCryptPasswordEncoder();
}

 @Bean
    public AuthenticationManager authManager(){
        return new ProviderManager(List.of(authenticationProvider()));
    }
        

@Bean
public UserDetailsService userDetailsService(){
    return new CustomUserDetailsService();
}

@Bean
public DaoAuthenticationProvider authenticationProvider(){
    DaoAuthenticationProvider authProvider=new DaoAuthenticationProvider();
    authProvider.setUserDetailsService(userDetailsService());
    authProvider.setPasswordEncoder(passwordEncoder());
    return authProvider;

}
    
}
