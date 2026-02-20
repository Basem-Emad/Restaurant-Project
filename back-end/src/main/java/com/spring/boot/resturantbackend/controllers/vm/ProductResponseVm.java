package com.spring.boot.resturantbackend.controllers.vm;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.spring.boot.resturantbackend.dto.ProductDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "ProductResponseVm", description = "Response VM containing a page of products and total count")
public class ProductResponseVm {

    @Schema(description = "List of products in the current response", example = "[]")
    private List<ProductDto> products;

    @Schema(description = "Total number of products available (across all pages)", example = "125")
    private Long totalProducts;
}
