package com.example.accountsapi.controller;

import com.example.accountsapi.exception.ResourceNotFoundException;
import com.example.accountsapi.model.Account;
import com.example.accountsapi.repository.AccountRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/v1")
public class AccountController {

  private final AccountRepository accountRepository;

  public AccountController(AccountRepository accountRepository) {
    this.accountRepository = accountRepository;
  }

  @GetMapping("/accounts")
  public List<Account> getAllAccounts() {
    return accountRepository.findAll();
  }

  @PostMapping("/accounts")
  public Account createAccount(@RequestBody Account account) {
    account.setId(null);
    return accountRepository.save(account);
  }

  @GetMapping("/accounts/{id}")
  public ResponseEntity<Account> getAccountById(@PathVariable String id) {
    Account account = accountRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Account not found for id :: " + id));
    return ResponseEntity.ok(account);
  }

  @PutMapping("/accounts/{id}")
  public ResponseEntity<Account> updateAccount(@PathVariable String id, @RequestBody Account details) {
    Account account = accountRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Account not found for id :: " + id));

    account.setFirstName(details.getFirstName());
    account.setLastName(details.getLastName());
    account.setCin(details.getCin());
    account.setAccountNumber(details.getAccountNumber());
    account.setAgency(details.getAgency());
    account.setAmount(details.getAmount());

    return ResponseEntity.ok(accountRepository.save(account));
  }

  @DeleteMapping("/accounts/{id}")
  public Map<String, Boolean> deleteAccount(@PathVariable String id) {
    Account account = accountRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Account not found for id :: " + id));

    accountRepository.delete(account);

    Map<String, Boolean> response = new HashMap<>();
    response.put("deleted", true);
    return response;
  }
}
