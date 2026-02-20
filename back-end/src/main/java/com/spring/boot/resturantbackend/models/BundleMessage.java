package com.spring.boot.resturantbackend.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Localized message container with optional code and args")
public class BundleMessage implements Serializable {
    private static final long serialVersionUID = 1L;

    @JsonProperty("message_ar")
    private String messageAr;

    @JsonProperty("message_en")
    private String messageEn;

    /** Optional message code or key for i18n lookup */
    private String code;

    /** Optional arguments for message formatting or interpolation */
    private List<String> args;

    public BundleMessage(String messageEn) {
        this.messageEn = messageEn;
    }

    public static BundleMessage ofEn(String messageEn) {
        return BundleMessage.builder().messageEn(messageEn).build();
    }

    public static BundleMessage of(String code, String messageEn, String messageAr, List<String> args) {
        return BundleMessage.builder()
                .code(code)
                .messageEn(messageEn)
                .messageAr(messageAr)
                .args(args)
                .build();
    }
}
