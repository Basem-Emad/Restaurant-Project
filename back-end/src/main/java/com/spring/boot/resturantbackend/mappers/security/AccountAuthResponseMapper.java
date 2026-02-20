package com.spring.boot.resturantbackend.mappers.security;

import com.spring.boot.resturantbackend.controllers.vm.Security.AccountAuthResponseVm;
import com.spring.boot.resturantbackend.dto.security.AccountDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = {RoleMapper.class})
public interface AccountAuthResponseMapper {

    @Mapping(target = "token", ignore = true)
    @Mapping(target = "userRoles", expression = "java(mapRoles(accountDto))")
    AccountAuthResponseVm toResponseVm(AccountDto accountDto);

    default List<String> mapRoles(AccountDto accountDto) {
        if (accountDto == null || accountDto.getRoles() == null) return java.util.Collections.emptyList();
        return accountDto.getRoles().stream().map(r -> r.getRole()).collect(Collectors.toList());
    }
}
