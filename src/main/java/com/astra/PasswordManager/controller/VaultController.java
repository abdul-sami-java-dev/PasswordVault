package com.astra.PasswordManager.controller;

import com.astra.PasswordManager.dto.VaultRequest;
import com.astra.PasswordManager.dto.VaultResponse;
import com.astra.PasswordManager.service.VaultService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vault")
public class VaultController {

    private final VaultService vaultService;

    public VaultController(VaultService vaultService) {
        this.vaultService = vaultService;
    }

    @PostMapping("/addCreds")
    public ResponseEntity<String> addCredentials(@RequestBody VaultRequest request) throws Exception {
        vaultService.addCredentials(request);
        return ResponseEntity.ok("Credentials Added");
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/viewCreds")
    public ResponseEntity<List<VaultResponse>>viewPass() throws Exception {
        return ResponseEntity.ok(vaultService.viewStoredCredentials());
    }

}
