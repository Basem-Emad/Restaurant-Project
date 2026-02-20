package com.spring.boot.resturantbackend.controllers.vm;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(name = "CategoryVm", description = "View model for category data returned by the API")
public class CategoryVm {

    @Schema(description = "Category identifier", example = "1")
    private Long id;

    @Schema(description = "Category name", example = "Beverages")
    private String name;

    @Schema(description = "URL or path to category logo image", example = "/images/categories/beverages.png")
    private String logo;

    @Schema(description = "Optional flag for category (e.g., featured, seasonal)", example = "featured")
    private String flag;
}
