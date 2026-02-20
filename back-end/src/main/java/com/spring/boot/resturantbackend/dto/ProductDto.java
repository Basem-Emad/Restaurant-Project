package com.spring.boot.resturantbackend.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.spring.boot.resturantbackend.controllers.vm.CategoryVm;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductDto {
    private Long id;

    @NotBlank(message = "not_empty.name")
    @Size(min = 7, max = 50, message = "size.name")
    private String name;

    @NotBlank(message = "not_empty.image_path")
    private String imagePath;

    @NotBlank(message = "not_empty.description")
    @Size(min = 10, max = 500, message = "size.description")
    private String description;

    @NotNull(message = "not_null.price")
    @PositiveOrZero(message = "price.must_be_positive_or_zero")
    private Double price;

    @Valid
    private CategoryVm category;
}
