package com.spring.boot.resturantbackend.setting;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;
import org.springframework.boot.convert.DurationUnit;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Duration;
import java.time.temporal.ChronoUnit;

@Component
@ConfigurationProperties(prefix = "token")
@Validated
@Getter
@Setter
public class JWTToken {

    @NotBlank(message = "token.secret.must_not_be_blank")
    private String secret;

    @NotNull(message = "token.time.must_not_be_null")
    @DurationUnit(ChronoUnit.SECONDS)
    private Duration time;
}
