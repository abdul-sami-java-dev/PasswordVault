package com.astra.PasswordManager.service;

import com.astra.PasswordManager.dto.RegisterRequest;
import com.astra.PasswordManager.enums.Role;
import com.astra.PasswordManager.model.Users;
import com.astra.PasswordManager.repository.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public Users register(RegisterRequest request){
        Users user = new Users();
        user.setUserName(request.getUserName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.ROLE_USER);
        return userRepo.save(user);
    }
}
