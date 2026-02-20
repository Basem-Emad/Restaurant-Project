package com.spring.boot.resturantbackend.exception;

import com.spring.boot.resturantbackend.models.BundleMessage;

public class ConflictException extends AppException {

    public ConflictException(String message) {
        super(message);
    }

    public ConflictException(String message, Throwable cause) {
        super(message, cause);
    }

    public ConflictException(BundleMessage bundleMessage) {
        super(bundleMessage);
    }

    public ConflictException(BundleMessage bundleMessage, Throwable cause) {
        super(bundleMessage, cause);
    }
}
