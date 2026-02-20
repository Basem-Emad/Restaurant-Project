package com.spring.boot.resturantbackend.controllers.vm;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "ProductVm", description = "View model for product data")
public class ProductVm {

    @Schema(description = "Product identifier", example = "1")
    private Long id;

    @NotEmpty(message = "not_empty.product.name")
    @Schema(description = "Product name", example = "Cheeseburger", required = true)
    private String name;

    @Schema(description = "Path or URL to product image", example = "/images/products/cheeseburger.png")
    private String imagePath;

    @Schema(description = "Product description", example = "Delicious grilled cheeseburger with special sauce")
    private String description;

    @NotNull(message = "not_null.product.price")
    @Positive(message = "positive.product.price")
    @Schema(description = "Product price in the default currency", example = "12.5", required = true)
    private Double price;
}
