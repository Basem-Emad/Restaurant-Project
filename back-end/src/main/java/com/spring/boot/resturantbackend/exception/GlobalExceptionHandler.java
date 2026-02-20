package com.spring.boot.resturantbackend.exception;

import com.spring.boot.resturantbackend.dto.ExceptionDto;
import com.spring.boot.resturantbackend.models.BundleMessage;
import com.spring.boot.resturantbackend.services.BundleTranslationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@Order(Ordered.HIGHEST_PRECEDENCE)
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    private final BundleTranslationService bundleTranslationService;

    public GlobalExceptionHandler(BundleTranslationService bundleTranslationService) {
        this.bundleTranslationService = bundleTranslationService;
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ExceptionDto> handleNotFound(NotFoundException ex) {
        log.warn("NotFoundException: {}", ex.getMessage());
        BundleMessage bundle = ex.getBundleMessage() != null
                ? ex.getBundleMessage()
                : bundleTranslationService.getBundleMessageWithArAndEn(ex.getMessage());
        ExceptionDto dto = ExceptionDto.fromBundle(bundle);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(dto);
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ExceptionDto> handleBusiness(BusinessException ex) {
        log.warn("BusinessException: {}", ex.getMessage());
        BundleMessage bundle = ex.getBundleMessage() != null
                ? ex.getBundleMessage()
                : bundleTranslationService.getBundleMessageWithArAndEn(ex.getMessage());
        ExceptionDto dto = ExceptionDto.fromBundle(bundle);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ExceptionDto> handleBadRequest(BadRequestException ex) {
        log.warn("BadRequestException: {}", ex.getMessage());
        BundleMessage bundle = ex.getBundleMessage() != null
                ? ex.getBundleMessage()
                : bundleTranslationService.getBundleMessageWithArAndEn(ex.getMessage());
        ExceptionDto dto = ExceptionDto.fromBundle(bundle);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionDto> handleValidation(MethodArgumentNotValidException ex) {
        String details = ex.getBindingResult().getFieldErrors().stream()
                .map(this::formatFieldError)
                .collect(Collectors.joining("; "));
        log.warn("Validation failed: {}", details);

        // use first field error message key to translate
        FieldError fieldError = ex.getBindingResult().getFieldErrors().get(0);
        String errorKey = fieldError.getDefaultMessage();
        BundleMessage bundle = bundleTranslationService.getBundleMessageWithArAndEn(errorKey);

        ExceptionDto dto = ExceptionDto.fromBundle(bundle);
        dto.setCode("VALIDATION_ERROR");
        dto.setDetails(details);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionDto> handleGeneric(Exception ex) {
        log.error("Unhandled exception", ex);
        BundleMessage bundle = bundleTranslationService.getBundleMessageWithArAndEn("something.error");
        ExceptionDto dto = ExceptionDto.fromBundle(bundle);
        dto.setCode("INTERNAL_ERROR");
        dto.setDetails(ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(dto);
    }

    private String formatFieldError(FieldError fieldError) {
        String field = fieldError.getField();
        String msg = fieldError.getDefaultMessage();
        return field + ": " + msg;
    }
}
