package com.spring.boot.resturantbackend.dto.security;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class AccountDto {
    private Long id;

    @NotBlank(message = "not_empty.username")
    @Size(min = 7, message = "size.username")
    private String username;

    @NotNull(message = "not_null.enabled")
    private Boolean enabled;

    @Valid
    private List<RoleDto> roles;

    @Valid
    private AccountDetailsDto accountDetails;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Size(min = 7, message = "size.password")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z\\d]).{7,}$",
            message = "error.password"
    )
    private String password;
}
