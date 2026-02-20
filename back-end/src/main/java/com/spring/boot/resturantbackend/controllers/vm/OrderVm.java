package com.spring.boot.resturantbackend.controllers.vm;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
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
@Schema(name = "OrderVm", description = "View model for an order item with quantity")
public class OrderVm {

    @Schema(description = "Order item identifier", example = "1")
    private Long id;

    @NotNull(message = "not_null.quantity")
    @Min(value = 1, message = "min.quantity")
    @Schema(description = "Quantity of the item (must be >= 1)", example = "2", required = true)
    private Integer quantity;
}
