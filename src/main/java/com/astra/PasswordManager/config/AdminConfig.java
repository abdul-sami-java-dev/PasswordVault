package com.astra.PasswordManager.config;

import com.astra.PasswordManager.enums.Role;
import com.astra.PasswordManager.model.Users;
import com.astra.PasswordManager.repository.UserRepo;
import com.astra.PasswordManager.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminConfig {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    @Value("${admin.name}")
    private String name;

    @Value("${admin.email}")
    private String email;

    @Value("${admin.password}")
    private String password;

    public AdminConfig(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }
    @Bean
    CommandLineRunner init(){
        return args -> {
            if (userRepo.findByEmail(email).isEmpty()){
                Users users = new Users();
                users.setUserName(name);
                users.setEmail(email);
                users.setPassword(passwordEncoder.encode(password));
                users.setRole(Role.ROLE_ADMIN);
                userRepo.save(users);
            }
        };
    }
}
