package com.spring.boot.resturantbackend.controllers;

import com.spring.boot.resturantbackend.dto.ContactInfoDto;
import com.spring.boot.resturantbackend.dto.ExceptionDto;
import com.spring.boot.resturantbackend.services.ContactInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Tag(name = "Contact Info Controller", description = "Endpoints to get and update restaurant contact information")
@RestController
@RequestMapping("/contact")
@Validated
@CrossOrigin(origins = "http://localhost:4200")
public class ContactInfoController {

    private final ContactInfoService contactInfoService;

    public ContactInfoController(ContactInfoService contactInfoService) {
        this.contactInfoService = contactInfoService;
    }

    @Operation(summary = "Get contact information", description = "Returns the restaurant contact information")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contact information retrieved successfully"),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class)))
    })
    @GetMapping
    public ResponseEntity<ContactInfoDto> getContactInfo() {
        ContactInfoDto dto = contactInfoService.getContactInfo();
        return ResponseEntity.ok(dto);
    }

    @Operation(summary = "Create or update contact information", description = "Create new or update existing contact information")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contact information updated successfully"),
            @ApiResponse(responseCode = "201", description = "Contact information created successfully"),
            @ApiResponse(responseCode = "400", description = "Validation error or bad request",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = ExceptionDto.class)))
    })
    @PutMapping
    public ResponseEntity<ContactInfoDto> upsertContactInfo(@RequestBody @Valid ContactInfoDto contactInfoDto) {
        boolean isNewRequest = contactInfoDto.getId() == null;
        ContactInfoDto saved = contactInfoService.saveOrUpdate(contactInfoDto);

        if (isNewRequest) {
            return ResponseEntity.created(java.net.URI.create("/contact/" + saved.getId())).body(saved);
        }
        return ResponseEntity.ok(saved);
    }

    @PatchMapping("/{id}/reply")
    public ResponseEntity<ContactInfoDto> reply(@PathVariable Long id, @RequestBody String reply) {
        return ResponseEntity.ok(contactInfoService.replyToMessage(id, reply));
    }

    @GetMapping("/all")
    public ResponseEntity<List<ContactInfoDto>> getAll() {
        return ResponseEntity.ok(contactInfoService.getAllMessages());
    }
}
