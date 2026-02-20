package com.spring.boot.resturantbackend.utils;

import com.fasterxml.jackson.annotation.JsonValue;
import org.springframework.security.core.GrantedAuthority;

import java.util.Arrays;
import java.util.Optional;

public enum RoleEnum implements GrantedAuthority {
    ADMIN("ROLE_ADMIN"),
    USER("ROLE_USER");

    private final String authority;

    RoleEnum(String authority) {
        this.authority = authority;
    }

    @Override
    @JsonValue
    public String getAuthority() {
        return authority;
    }

    public static Optional<RoleEnum> fromAuthority(String authority) {
        if (authority == null) return Optional.empty();
        return Arrays.stream(values())
                .filter(r -> r.authority.equalsIgnoreCase(authority) ||
                        r.name().equalsIgnoreCase(authority.replace("ROLE_", "")))
                .findFirst();
    }

    @Override
    public String toString() {
        return authority;
    }
}
