package com.spring.boot.resturantbackend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

import java.util.Arrays;

@Configuration
public class MessageConfig {

    @Value("${spring.messages.basename:messages}")
    private String baseName;

    @Bean(name = "messageSource")
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();

        String[] basenames = Arrays.stream(baseName.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(s -> "classpath:" + s)
                .toArray(String[]::new);

        messageSource.setBasenames(basenames);
        messageSource.setDefaultEncoding("UTF-8");
        messageSource.setCacheSeconds(3600);
        messageSource.setUseCodeAsDefaultMessage(true);
        messageSource.setFallbackToSystemLocale(false);

        return messageSource;
    }
}
