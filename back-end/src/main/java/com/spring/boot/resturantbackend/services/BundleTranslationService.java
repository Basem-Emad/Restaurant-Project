package com.spring.boot.resturantbackend.services;

import com.spring.boot.resturantbackend.models.BundleMessage;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.Locale;
import java.util.Objects;

@Component
public class BundleTranslationService {

    private final MessageSource messageSource;

    public BundleTranslationService(MessageSource messageSource) {
        this.messageSource = Objects.requireNonNull(messageSource, "messageSource must not be null");
    }

    public BundleMessage getBundleMessageWithArAndEn(String key) {
        if (!StringUtils.hasText(key)) {
            return BundleMessage.builder().build();
        }

        String en = resolveMessageOrFallback(key, Locale.ENGLISH);
        String ar = resolveMessageOrFallback(key, new Locale("ar"));

        return BundleMessage.builder()
                .messageAr(ar)
                .messageEn(en)
                .code(key)
                .build();
    }

    public String getMessage(String key, Locale locale) {
        if (!StringUtils.hasText(key)) {
            return "";
        }
        Locale safeLocale = (locale == null) ? Locale.getDefault() : locale;
        return resolveMessageOrFallback(key, safeLocale);
    }

    private String resolveMessageOrFallback(String key, Locale locale) {
        return messageSource.getMessage(key, null, key, locale);
    }
}
