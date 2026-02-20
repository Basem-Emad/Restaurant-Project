package com.spring.boot.resturantbackend.exception;

import com.spring.boot.resturantbackend.models.BundleMessage;

public class ForbiddenException extends AppException {

    public ForbiddenException(String message) {
        super(message);
    }

    public ForbiddenException(String message, Throwable cause) {
        super(message, cause);
    }

    public ForbiddenException(BundleMessage bundleMessage) {
        super(bundleMessage);
    }

    public ForbiddenException(BundleMessage bundleMessage, Throwable cause) {
        super(bundleMessage, cause);
    }
}
