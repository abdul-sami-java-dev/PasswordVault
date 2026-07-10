package com.astra.PasswordManager.repository;

import com.astra.PasswordManager.model.PasswordVault;
import com.astra.PasswordManager.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VaultRepo extends JpaRepository<PasswordVault,Long> {
    Optional<PasswordVault> findBySiteName(String siteName);

    List<PasswordVault> findAllByUser(Users user);
}
