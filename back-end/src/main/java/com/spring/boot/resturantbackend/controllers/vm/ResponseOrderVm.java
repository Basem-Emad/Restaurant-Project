package com.spring.boot.resturantbackend.controllers.vm;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.spring.boot.resturantbackend.dto.ProductDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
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
@Schema(name = "ResponseOrderVm", description = "Response VM returned after placing an order")
public class ResponseOrderVm {

    @NotEmpty(message = "error.code.not_empty")
    @Schema(description = "Order reference code", example = "ORD-20260104-0001", required = true)
    private String code;

    @NotNull(message = "error.total_price.not_null")
    @PositiveOrZero(message = "error.total_price.positive_or_zero")
    @Schema(description = "Total price for the order", example = "45.50", required = true)
    private Double totalPrice;

    @NotNull(message = "error.total_number.not_null")
    @PositiveOrZero(message = "error.total_number.positive_or_zero")
    @Schema(description = "Total number of items in the order", example = "3", required = true)
    private Double totalNumber;

    @Schema(description = "List of products in this order")
    private List<ProductDto> products;
}
