package com.spring.boot.resturantbackend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Schema(name = "ChefDto", description = "Chef data transfer object")
public class ChefDto {
    private Long id;

    @NotBlank(message = "not_empty.name")
    @Size(min = 7, max = 100, message = "size.name")
    private String name;

    @NotBlank(message = "not_empty.spec")
    @Size(max = 200, message = "size.spec")
    private String spec;

    @NotBlank(message = "not_empty.image_path")
    @Size(max = 255, message = "size.image_path")
    @Pattern(
            regexp = "^(https?://).+",
            message = "not_valid.image_path"
    )
    private String logoPath;

    @NotBlank(message = "not_empty.face_link")
    @Size(max = 255, message = "size.face_link")
    @Pattern(
            regexp = "^(https?://).+",
            message = "not_valid.face_link"
    )
    private String faceLink;

    @NotBlank(message = "not_empty.twe_link")
    @Size(max = 255, message = "size.twe_link")
    @Pattern(
            regexp = "^(https?://).+",
            message = "not_valid.twe_link"
    )
    private String tweLink;

    @NotBlank(message = "not_empty.insta_link")
    @Size(max = 255, message = "size.insta_link")
    @Pattern(
            regexp = "^(https?://).+",
            message = "not_valid.insta_link"
    )
    private String instaLink;
}
