package com.spring.boot.resturantbackend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ContactInfoDto {
    private Long id;

    @NotBlank(message = "not_empty.name")
    @Size(min = 7, max = 100, message = "size.name")
    private String name;

    @NotBlank(message = "not_empty.email")
    @Email(message = "not_valid.email")
    private String email;

    @NotBlank(message = "not_empty.subject")
    @Size(min = 3, max = 150, message = "size.subject")
    private String subject;

    @NotBlank(message = "not_empty.message")
    @Size(min = 3, max = 2000, message = "size.message")
    private String message;

    @Size(max = 1000, message = "reply.too_long")
    private String adminReply;

    private boolean replied;
}
