package com.mhcoder.task_management.controller;


import com.mhcoder.task_management.Dto.ApiResponse;
import com.mhcoder.task_management.Dto.UserDto;
import com.mhcoder.task_management.Service.impl.UserServiceImpl;

import com.mhcoder.task_management.entity.User;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    UserServiceImpl userService;

    @GetMapping("/users")
    public List<UserDto> getAllUser(){

        return userService.getAllUser();
    }

    @PostMapping("/regUser")
    public ResponseEntity<ApiResponse> registerUser(@Valid @RequestBody User user) {
        User savedUser = userService.registerUser(user);
        String myMessage="Student data saved successfully..";
        ApiResponse response = new ApiResponse(myMessage, savedUser);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/users/{id}")
    public User getById(@PathVariable  Long id){
        return userService.getByIdUser(id);
    }

    @PutMapping("/users/update/{id}")
    public User updateById(@PathVariable Long id, @RequestBody User user) {
        // Save करके updated user return करो
        return userService.updateById(id,user);
    }

    @DeleteMapping("/users/delete/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id) {
        userService.deleteById(id);
        return ResponseEntity.ok("User deleted successfully with id: " + id);
    }



//    @PostMapping("/loginEmp")
//    public Object login(@RequestBody LoginRequest request){
//
//        return userService.loginUser(
//                request.getEmail(),
//                request.getPassword()
//        );
//    }
}
