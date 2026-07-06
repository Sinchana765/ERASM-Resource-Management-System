package com.demo.erasm_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.erasm_project.dto.LoginRequest;
import com.demo.erasm_project.dto.LoginResponse;
import com.demo.erasm_project.entity.User;
import com.demo.erasm_project.security.JwtUtil;
import com.demo.erasm_project.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;


    @PostMapping("/register")
    public ResponseEntity<User> registerUser(
            @RequestBody User user) {

        User savedUser =
                userService.addUser(user);

        return new ResponseEntity<>(
                savedUser,
                HttpStatus.CREATED
        );
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getEmail(),
                                request.getPassword()
                        )
                );

        String email =
                authentication.getName();
        String token =
                jwtUtil.generateToken(email);

   
        User user =
                userService.getUserByEmail(email);

        String role = "USER";

        
        if (user.getRole() != null &&
                user.getRole().getName() != null) {

            role = user.getRole().getName();
        }

        LoginResponse response =
                new LoginResponse(
                        token,
                        user.getEmail(),
                        role,
                        "Login successful"
                );

        return ResponseEntity.ok(response);
    }
}