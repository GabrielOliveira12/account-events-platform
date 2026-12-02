package com.project.account_service.infrastructure.in.web.controller;

import com.project.account_service.application.port.in.AccountUseCase;
import com.project.account_service.domain.model.Account;
import com.project.account_service.infrastructure.in.web.dto.CreateAccountRequest;
import com.project.account_service.infrastructure.in.web.dto.AccountResponse;
import com.project.account_service.infrastructure.in.web.dto.UpdateAccountRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    private final AccountUseCase accountUseCase;

    public AccountController(AccountUseCase accountUseCase) {
        this.accountUseCase = accountUseCase;
    }

    @PostMapping
    public ResponseEntity<AccountResponse> create(@RequestBody CreateAccountRequest accountRequest) {

        Account account = accountUseCase.create(
                accountRequest.accountNumber(),
                accountRequest.balance(),
                accountRequest.status()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(AccountResponse.fromDomain(account));
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> listAll() {
        List<AccountResponse> accounts = accountUseCase.listAll()
                .stream()
                .map(AccountResponse::fromDomain)
                .toList();

        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getById(@PathVariable("id") UUID id) {
        Account account = accountUseCase.getById(id);
        return ResponseEntity.ok(AccountResponse.fromDomain(account));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountResponse> update(@PathVariable("id") UUID id, @RequestBody UpdateAccountRequest accountRequest) {
        System.out.println(accountRequest.status());
        Account account = accountUseCase.update(
                id,
                accountRequest.balance(),
                accountRequest.status()
        );

        return ResponseEntity.ok(AccountResponse.fromDomain(account));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") UUID id) {
        accountUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
