package com.bank.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bank.dto.*;
import com.bank.entity.Account;
import com.bank.exception.AccountNotFoundException;
import com.bank.repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repository;

    public AccountServiceImpl(AccountRepository repository) {
        this.repository = repository;
    }

    private AccountResponseDTO mapToDTO(Account acc) {
        AccountResponseDTO dto = new AccountResponseDTO();
        dto.setId(acc.getId());
        dto.setHolderName(acc.getHolderName());
        dto.setBalance(acc.getBalance());
        return dto;
    }

    @Override
    public AccountResponseDTO createAccount(AccountRequestDTO dto) {
        Account acc = new Account();
        acc.setHolderName(dto.getHolderName());
        acc.setBalance(dto.getBalance());
        return mapToDTO(repository.save(acc));
    }

    @Override
    public AccountResponseDTO getAccount(Long id) {
        Account acc = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
        return mapToDTO(acc);
    }

    @Override
    public List<AccountResponseDTO> getAllAccounts() {
        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AccountResponseDTO deposit(Long id, double amount) {
        Account acc = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
        acc.setBalance(acc.getBalance() + amount);
        return mapToDTO(repository.save(acc));
    }

    @Override
    public AccountResponseDTO withdraw(Long id, double amount) {
        Account acc = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        if (acc.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        acc.setBalance(acc.getBalance() - amount);
        return mapToDTO(repository.save(acc));
    }

    @Override
    public double checkBalance(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"))
                .getBalance();
    }
}
