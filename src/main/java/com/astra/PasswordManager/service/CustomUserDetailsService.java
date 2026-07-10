package com.astra.PasswordManager.service;

import com.astra.PasswordManager.Principal.UserPrincipal;
import com.astra.PasswordManager.model.Users;
import com.astra.PasswordManager.repository.UserRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepo userRepo;

    public CustomUserDetailsService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Users users = userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("Email Not Found"));
        return new UserPrincipal(users);
    }
}
