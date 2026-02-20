package com.spring.boot.resturantbackend.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.spring.boot.resturantbackend.controllers.vm.ProductVm;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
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
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "Category Dto", description = "category dto contains id, name, logo, flag, products")
public class CategoryDto {
    private Long id;

    @NotBlank(message = "not_empty.name")
    @Size(min = 7, max = 50, message = "size.name")
    @Schema(name = "name", description = "name for category", example = "Main Dishes")
    private String name;

    @NotBlank(message = "not_empty.logo")
    @Size(max = 255, message = "size.logo")
    @Schema(description = "URL or identifier for category logo", example = "https://cdn.example.com/logo.png")
    private String logo;

    @NotBlank(message = "not_empty.flag")
    @Size(max = 50, message = "size.flag")
    @Schema(description = "flag or short code for category", example = "main")
    private String flag;

    @Valid
    @Schema(name = "products", description = "list of products (List<ProductVm>)")
    private List<ProductVm> products;
}
