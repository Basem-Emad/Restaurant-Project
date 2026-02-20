package com.spring.boot.resturantbackend.dto.security;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class AccountDetailsDto {
    private Long id;

    @NotBlank(message = "not_empty.phone_number")
    @Size(min = 7, max = 20, message = "size.phone_number")
    @Pattern(regexp = "^[+\\d][\\d\\s-]{6,19}$", message = "not_valid.phone_number")
    private String phoneNumber;

    @NotNull(message = "not_null.age")
    @Min(value = 16, message = "error.age.min")
    @Max(value = 80, message = "error.age.max")
    private Integer age;

    @NotBlank(message = "not_empty.address")
    @Size(min = 5, max = 255, message = "size.address")
    private String address;
}
