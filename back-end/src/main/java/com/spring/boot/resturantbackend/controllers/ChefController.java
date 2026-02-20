package com.spring.boot.resturantbackend.controllers;

import com.spring.boot.resturantbackend.dto.ChefDto;
import com.spring.boot.resturantbackend.dto.ExceptionDto;
import com.spring.boot.resturantbackend.services.ChefService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(
        name = "Chef Controller",
        description = "get all chefs"
)
@RestController
@RequestMapping("/chefs")
@Validated
@CrossOrigin(origins = "http://localhost:4200")
public class ChefController {

    private final ChefService chefService;

    public ChefController(ChefService chefService) {
        this.chefService = chefService;
    }

    @Operation(
            summary = "Get all chefs",
            description = "Returns all chefs available in the restaurant"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully retrieved chefs"),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class)))
    })
    @GetMapping("/all-chefs")
    public ResponseEntity<List<ChefDto>> getAllChefs() {
        List<ChefDto> chefs = chefService.getAllChefs();
        return ResponseEntity.ok(chefs);
    }
}
