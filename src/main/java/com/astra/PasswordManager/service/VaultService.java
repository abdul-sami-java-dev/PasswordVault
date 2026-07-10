package com.astra.PasswordManager.service;

import com.astra.PasswordManager.dto.VaultRequest;
import com.astra.PasswordManager.dto.VaultResponse;
import com.astra.PasswordManager.model.PasswordVault;
import com.astra.PasswordManager.model.Users;
import com.astra.PasswordManager.repository.UserRepo;
import com.astra.PasswordManager.repository.VaultRepo;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VaultService {

    private final VaultRepo vaultRepo;
    private final AesService aesService;
    private final UserRepo userRepo;

    public VaultService(VaultRepo vaultRepo, AesService aesService, UserRepo userRepo) {
        this.vaultRepo = vaultRepo;
        this.aesService = aesService;
        this.userRepo = userRepo;
    }

    public PasswordVault addCredentials(VaultRequest request) throws Exception {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = userRepo.findByEmail(email).orElseThrow();
        PasswordVault passwordVault = new PasswordVault();
        passwordVault.setSiteName(request.getSiteName());
        passwordVault.setSiteUrl(request.getSiteUrl());
        passwordVault.setSitePassword(aesService.encrypt(request.getSitePassword()));
        passwordVault.setUser(user);
        return vaultRepo.save(passwordVault);
    }

    public List<VaultResponse> viewStoredCredentials() throws Exception {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = userRepo.findByEmail(email).orElseThrow();
        List<PasswordVault> vault = vaultRepo.findAllByUser(user);
        return vault.stream()
                .map(vaults-> {
                    try {
                        return new VaultResponse(
                                vaults.getSiteName(),
                                vaults.getSiteUrl(),
                                aesService.decrypt(vaults.getSitePassword())
                        );
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                })
                .toList();
    }
}
