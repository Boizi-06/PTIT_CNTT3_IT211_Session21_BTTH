package com.example.btth.service;

import com.example.btth.dto.LoginRequest;
import com.example.btth.entity.User;
import com.example.btth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public User register(User user){

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        user.setEnabled(true);

        return userRepository.save(user);
    }

    public User login(LoginRequest request){

        User user = userRepository
                .findByUsername(request.getUsername())
                .orElseThrow(
                        () -> new RuntimeException(
                                "Username not found"
                        )
                );

        if(!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )){
            throw new RuntimeException(
                    "Wrong password"
            );
        }

        return user;
    }
}