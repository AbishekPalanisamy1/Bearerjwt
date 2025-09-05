package com.example.Bearerjwt.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Bearerjwt.Model.UserEntity;

public interface UserRepo extends JpaRepository<UserEntity,Integer> {


Optional  <UserEntity> findByName(String name);
    
}
