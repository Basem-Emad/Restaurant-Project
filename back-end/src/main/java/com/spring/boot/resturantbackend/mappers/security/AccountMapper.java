package com.spring.boot.resturantbackend.mappers.security;

import com.spring.boot.resturantbackend.controllers.vm.Security.AccountAuthRequestVm;
import com.spring.boot.resturantbackend.controllers.vm.Security.AccountAuthResponseVm;
import com.spring.boot.resturantbackend.dto.security.AccountDto;
import com.spring.boot.resturantbackend.models.security.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public interface AccountMapper {

    @Mapping(target = "accountDetails.id", source = "accountDetails.id")
    AccountDto toAccountDto(Account account);

    @Mapping(target = "accountDetails.account", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    Account toAccount(AccountDto accountDto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "enabled", constant = "true")
    AccountDto toAccountDto(AccountAuthRequestVm accountAuthRequestVm);

    @Mapping(target = "token", ignore = true)
    AccountAuthResponseVm toAccountResponseVm(AccountDto accountDto);
}