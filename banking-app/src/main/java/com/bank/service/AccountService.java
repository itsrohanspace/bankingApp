package com.bank.service;

import com.bank.dto.AccountRequestDTO;
import com.bank.dto.AccountResponseDTO;

import java.util.List;

public interface AccountService {

    AccountResponseDTO createAccount(AccountRequestDTO dto);
    AccountResponseDTO getAccount(Long id);
    List<AccountResponseDTO> getAllAccounts();
    AccountResponseDTO deposit(Long id, double amount);
    AccountResponseDTO withdraw(Long id, double amount);
    double checkBalance(Long id);
}
