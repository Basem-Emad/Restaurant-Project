package com.spring.boot.resturantbackend.controllers.vm.Security;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Schema(name = "AccountAuthRequestVm", description = "Request VM for account sign-up and login")
public class AccountAuthRequestVm {

    @NotEmpty(message = "not_empty.username")
    @Size(min = 7, message = "size.username")
    @Schema(description = "Unique username (min 7 chars)", example = "basem123")
    private String username;

    @NotEmpty(message = "not_empty.password")
    @Size(min = 7, message = "size.password")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z\\d]).{7,}$",
            message = "error.password"
    )
    @JsonProperty(access = Access.WRITE_ONLY)
    @Schema(description = "Password (min 7 chars, must include upper, lower, digit and special char)", example = "P@ssw0rd!")
    private String password;
}
