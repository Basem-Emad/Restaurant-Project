package com.spring.boot.resturantbackend.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.spring.boot.resturantbackend.models.BundleMessage;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExceptionDto {
    private String code;
    private String message;
    private String details;
    private Long timestamp;
    private BundleMessage bundleMessage;

    public static ExceptionDto fromBundle(BundleMessage bundleMessage) {
        if (bundleMessage == null) return null;

        String code = bundleMessage.getCode();

        String message = firstNonEmpty(bundleMessage.getMessageEn(), bundleMessage.getMessageAr());

        String details = null;
        List<String> args = bundleMessage.getArgs();
        if (args != null && !args.isEmpty()) {
            details = String.join(", ", args);
        } else if (bundleMessage.getMessageAr() != null && !bundleMessage.getMessageAr().isBlank()) {
            details = bundleMessage.getMessageAr();
        }

        return ExceptionDto.builder()
                .code(code)
                .message(message)
                .details(details)
                .timestamp(System.currentTimeMillis())
                .bundleMessage(bundleMessage)
                .build();
    }

    private static String firstNonEmpty(String... values) {
        if (values == null) return null;
        for (String v : values) {
            if (v != null && !v.isBlank()) return v;
        }
        return null;
    }
}
