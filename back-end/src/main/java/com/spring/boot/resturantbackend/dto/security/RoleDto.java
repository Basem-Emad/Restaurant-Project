package com.spring.boot.resturantbackend.dto.security;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Schema(description = "Role data transfer object")
public class RoleDto {
    private Long id;

    @NotBlank(message = "not_empty.role")
    @Size(min = 2, max = 50, message = "size.role")
    @Schema(description = "Role name, e.g. ROLE_ADMIN or ADMIN", example = "ROLE_USER")
    private String role;
}
