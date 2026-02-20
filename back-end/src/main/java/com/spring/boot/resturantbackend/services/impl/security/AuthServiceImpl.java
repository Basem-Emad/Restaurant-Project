package com.spring.boot.resturantbackend.services.impl.security;

import com.spring.boot.resturantbackend.config.security.TokenHandler;
import com.spring.boot.resturantbackend.controllers.vm.Security.AccountAuthRequestVm;
import com.spring.boot.resturantbackend.controllers.vm.Security.AccountAuthResponseVm;
import com.spring.boot.resturantbackend.dto.security.AccountDto;
import com.spring.boot.resturantbackend.mappers.security.AccountMapper;
import com.spring.boot.resturantbackend.services.security.AccountService;
import com.spring.boot.resturantbackend.services.security.AuthService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AccountService accountService;
    private final TokenHandler tokenHandler;
    private final PasswordEncoder passwordEncoder;
    private final AccountMapper accountMapper;

    @Override
    public AccountAuthResponseVm signUp(AccountAuthRequestVm accountAuthRequestVm) {
        AccountDto accountDto = accountMapper.toAccountDto(accountAuthRequestVm);
        accountDto = accountService.createAccount(accountDto);
        AccountAuthResponseVm accountAuthResponseVm = accountMapper.toAccountResponseVm(accountDto);
        accountAuthResponseVm.setToken(tokenHandler.generateToken(accountDto));
        accountAuthResponseVm.setUserRoles(getAccountRoles(accountDto));
        return accountAuthResponseVm;
    }

    @Override
    public AccountAuthResponseVm login(AccountAuthRequestVm accountAuthRequestVm) {
        if (accountAuthRequestVm == null || !StringUtils.hasText(accountAuthRequestVm.getUsername())) {
            throw new IllegalArgumentException("username.must_not_be_empty");
        }

        AccountDto accountDto = accountService.getAccountByUsername(accountAuthRequestVm.getUsername());
        if (accountDto == null) {
            throw new EntityNotFoundException("not_found.account");
        }

        if (!passwordEncoder.matches(accountAuthRequestVm.getPassword(), accountDto.getPassword())) {
            throw new IllegalArgumentException("error.invalid.credentials");
        }

        AccountAuthResponseVm accountAuthResponseVm = accountMapper.toAccountResponseVm(accountDto);
        accountAuthResponseVm.setToken(tokenHandler.generateToken(accountDto));
        accountAuthResponseVm.setUserRoles(getAccountRoles(accountDto));
        return accountAuthResponseVm;
    }

    private List<String> getAccountRoles(AccountDto accountDto) {
        if (accountDto.getRoles() == null) return new ArrayList<>();
        return accountDto.getRoles().stream()
                .map(roleDto -> roleDto.getRole().trim())
                .collect(Collectors.toList());
    }
}
