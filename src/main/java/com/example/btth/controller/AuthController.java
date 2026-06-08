package com.example.btth.controller;

import com.example.btth.dto.LoginRequest;
import com.example.btth.entity.User;
import com.example.btth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public User register(
            @RequestBody User user
    ){
        return authService.register(user);
    }

    @PostMapping("/login")
    public User login(
            @RequestBody LoginRequest request
    ){
        return authService.login(request);
    }
}