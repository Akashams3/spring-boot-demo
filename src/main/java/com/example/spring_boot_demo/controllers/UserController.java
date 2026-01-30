package com.example.spring_boot_demo.controllers;
import com.example.spring_boot_demo.entity.UserEntity;
import com.example.spring_boot_demo.exceptions.ResourceNotFoundException;
import com.example.spring_boot_demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")

public class UserController {
    @Autowired
    private UserRepository userRepository;
    @GetMapping("/show")
    public List<UserEntity> getUser(){

        return  userRepository.findAll();
    }
    @PostMapping("/new")
    public  UserEntity setUser(@RequestBody UserEntity user){

        return userRepository.save(user);
    }
    @GetMapping("/show/{id}")
    public UserEntity getUserById(@PathVariable Long id) {
        return userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User not found with this id:"+id));

    }
    @PutMapping("/update/{id}")
    public UserEntity updateUser(@PathVariable Long id ,@RequestBody UserEntity user){
        UserEntity userData=userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found with this id:"+id));
        userData.setName(user.getName());
        userData.setEmail(user.getEmail());
        userData.setRole(user.getRole());
        userData.setPassword(user.getPassword());
        return userRepository.save(userData);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id){
        UserEntity userData=userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found with this id:"+id));
        userRepository.delete(userData);
        return ResponseEntity.ok().build();
    }
    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteAllUser(){
        userRepository.deleteAll();
        return ResponseEntity.ok().build();
    }
}
