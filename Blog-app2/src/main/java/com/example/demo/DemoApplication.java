package com.example.demo;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
    @Bean
public ModelMapper modelMapper(){
        return new ModelMapper();
}

//    CommandLineRunner encodePasswords(UserRepository userRepo,
//                                      PasswordEncoder encoder) {
//        return args -> {
//            for (User u : userRepo.findAll()) {
//                if (!u.getPassword().startsWith("$2a$")) {
//                    u.setPassword(encoder.encode(u.getPassword()));
//                }
//            }
//            userRepo.saveAll(userRepo.findAll());
//            System.out.println("✅ Old passwords encoded");
//        };
//    }



}
