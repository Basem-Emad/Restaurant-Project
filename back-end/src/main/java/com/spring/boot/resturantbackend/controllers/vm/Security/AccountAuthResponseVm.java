package com.spring.boot.resturantbackend.controllers.vm.Security;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "AccountAuthResponseVm", description = "Response VM returned after authentication or account creation")
public class AccountAuthResponseVm {

    @Schema(description = "Account identifier", example = "1")
    private Long id;

    @Schema(description = "Username of the account", example = "basem123")
    private String username;

    @JsonProperty(access = Access.READ_ONLY)
    @Schema(description = "JWT token (read-only)", example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
    private String token;

    @Schema(description = "List of user roles", example = "[\"ADMIN\",\"USER\"]")
    private List<String> userRoles;
}
