package com.spring.boot.resturantbackend.services.impl.security;

import com.spring.boot.resturantbackend.dto.security.AccountDto;
import com.spring.boot.resturantbackend.mappers.security.AccountMapper;
import com.spring.boot.resturantbackend.mappers.security.RoleMapper;
import com.spring.boot.resturantbackend.models.security.Account;
import com.spring.boot.resturantbackend.models.security.Role;
import com.spring.boot.resturantbackend.repositories.security.AccountRepo;
import com.spring.boot.resturantbackend.services.security.AccountService;
import com.spring.boot.resturantbackend.services.security.RoleService;
import com.spring.boot.resturantbackend.utils.RoleEnum;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AccountServiceImpl implements AccountService {

    private final AccountRepo accountRepo;
    private final PasswordEncoder passwordEncoder;
    private final RoleService roleService;
    private final AccountMapper accountMapper;
    private final RoleMapper roleMapper;

    @Override
    @Transactional(readOnly = true)
    public List<AccountDto> getAccounts() {
        List<Account> users = accountRepo.findAll();
        if (users.isEmpty()) {
            throw new EntityNotFoundException("empty.accounts");
        }
        return users.stream()
                .map(accountMapper::toAccountDto)
                .collect(Collectors.toList());
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        validateCreateAccount(accountDto);
        accountDto.setEnabled(true);
        Account user = accountMapper.toAccount(accountDto);

        if (StringUtils.hasText(accountDto.getPassword())) {
            user.setPassword(passwordEncoder.encode(accountDto.getPassword()));
        } else {
            throw new IllegalArgumentException("password.must_be_provided");
        }

        initRoleToUser(user);

        Account saved = accountRepo.save(user);
        return accountMapper.toAccountDto(saved);
    }

    private void initRoleToUser(Account user) {
        Role role = roleMapper.toRole(roleService.findByRole(RoleEnum.USER.toString()));
        List<Role> roles = user.getRoles();
        if (roles == null) {
            roles = new ArrayList<>();
        }
        boolean alreadyAssigned = roles.stream().anyMatch(r -> r.getRole().equalsIgnoreCase(role.getRole()));
        if (!alreadyAssigned) {
            roles.add(role);
        }
        user.setRoles(roles);
    }

    private void validateCreateAccount(AccountDto accountDto) {
        if (accountDto == null) {
            throw new IllegalArgumentException("accountDto.must_be_provided");
        }
        if (accountDto.getId() != null) {
            throw new IllegalArgumentException("id.must_be.null");
        }
        if (!StringUtils.hasText(accountDto.getUsername())) {
            throw new IllegalArgumentException("username.must_not_be_empty");
        }
        if (accountRepo.existsByUsername(accountDto.getUsername())) {
            throw new IllegalArgumentException("account.exists");
        }
    }

    @Override
    public AccountDto updateAccount(AccountDto accountDto) {
        if (accountDto == null || accountDto.getId() == null) {
            throw new IllegalArgumentException("id.must_be.not_null");
        }

        // ensure account exists
        Account existing = accountRepo.findById(accountDto.getId())
                .orElseThrow(() -> new EntityNotFoundException("not_found.account"));

        // map incoming DTO to entity but preserve fields you don't want overwritten
        Account toSave = accountMapper.toAccount(accountDto);

        // if password provided, encode it; otherwise keep existing password
        if (StringUtils.hasText(accountDto.getPassword())) {
            toSave.setPassword(passwordEncoder.encode(accountDto.getPassword()));
        } else {
            toSave.setPassword(existing.getPassword());
        }

        // preserve or merge relations if needed (example: roles)
        if (toSave.getRoles() == null || toSave.getRoles().isEmpty()) {
            toSave.setRoles(existing.getRoles());
        }

        Account saved = accountRepo.save(toSave);
        return accountMapper.toAccountDto(saved);
    }

    @Override
    public void deleteAccount(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("id.must_be.not_null");
        }
        if (!accountRepo.existsById(id)) {
            throw new EntityNotFoundException("not_found.account");
        }
        accountRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public AccountDto getAccountById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("id.must_be.not_null");
        }
        return accountRepo.findById(id)
                .map(accountMapper::toAccountDto)
                .orElseThrow(() -> new EntityNotFoundException("not_found.account"));
    }

    @Override
    @Transactional(readOnly = true)
    public AccountDto getAccountByUsername(String username) {
        if (!StringUtils.hasText(username)) {
            throw new IllegalArgumentException("not_empty.name");
        }
        Optional<Account> result = accountRepo.findByUsername(username);
        return result.map(accountMapper::toAccountDto).orElse(null);
    }
}
