package com.bank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.bank.dto.*;
import com.bank.service.AccountService;

@RestController
@RequestMapping("/api/accounts")

public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public AccountResponseDTO create(@RequestBody AccountRequestDTO dto) {
        return service.createAccount(dto);
    }

    @GetMapping("/{id}")
    public AccountResponseDTO get(@PathVariable Long id) {
        return service.getAccount(id);
    }

    @GetMapping
    public List<AccountResponseDTO> getAll() {
        return service.getAllAccounts();
    }

    @PutMapping("/{id}/deposit")
    public AccountResponseDTO deposit(@PathVariable Long id,
                                      @RequestParam double amount) {
        return service.deposit(id, amount);
    }

    @PutMapping("/{id}/withdraw")
    public AccountResponseDTO withdraw(@PathVariable Long id,
                                       @RequestParam double amount) {
        return service.withdraw(id, amount);
    }

    @GetMapping("/{id}/balance")
    public double balance(@PathVariable Long id) {
        return service.checkBalance(id);
    }
}
