package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.payloads.LoginRequest;
import com.example.demo.security.JwtUtil;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    private UserService userService;


     @PostMapping("/register")

    public ResponseEntity<User> register(@RequestBody User user){
        User savedUser = userService.registerUser(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @PostMapping("/login")

    public Object login(@RequestBody LoginRequest req) {

        try {
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            req.getUsername(), req.getPassword()
                    )
            );

        }  catch (Exception e) {
            // Username ya password galat → 401 Unauthorized
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Username or Password is incorrect");
        }

        final UserDetails userDetails = userDetailsService.loadUserByUsername(req.getUsername());

        //Genrate jwt token

        final String token = jwtUtil.generateToken(userDetails.getUsername());

        return token;

    }

    @GetMapping("/hello")

    public String hello() {

        return "Hello! JWT authentication is working ";

    }
}