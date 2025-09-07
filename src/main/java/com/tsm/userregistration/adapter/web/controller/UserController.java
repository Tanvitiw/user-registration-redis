package com.tsm.userregistration.adapter.web.controller;

import com.tsm.userregistration.application.service.UserService;
import com.tsm.userregistration.adapter.web.dto.UserRequest;
import com.tsm.userregistration.adapter.web.dto.UserResponse;
import com.tsm.userregistration.domain.model.User;
import com.tsm.userregistration.adapter.mapper.UserMapper;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    public UserController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @PostMapping("/register")
    public UserResponse register(@RequestBody UserRequest request) {
        User user = userMapper.toDomain(request);
        User savedUser = userService.register(user);
        return userMapper.toResponse(savedUser);
    }

    @PutMapping("/update")
    public UserResponse update(@RequestBody UserRequest request) {
        User user = userMapper.toDomain(request);
        User updatedUser = userService.update(user);
        return userMapper.toResponse(updatedUser);
    }

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable Integer id) {
        User user = userService.getUserById(id);
        return userMapper.toResponse(user);
    }

    @PostMapping("/login")
    public UserResponse login(@RequestBody UserRequest request) {
        User user = userService.login(request.getEmail(), request.getPassword())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));
        return userMapper.toResponse(user);
    }
}
