package com.example.demo.security;

import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordEncryptor implements CommandLineRunner
{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public PasswordEncryptor(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override

    public void run(String... args) throws Exception {
        userRepository.findAll().forEach(user -> {
            if (!user.getPassword().startsWith("$2a$")) {  // check if already encrypted
                user.setPassword(passwordEncoder.encode(user.getPassword()));
                userRepository.save(user);
            }
        });
        System.out.println("All passwords encrypted with BCrypt!");
    }
}


