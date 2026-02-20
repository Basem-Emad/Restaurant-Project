package com.spring.boot.resturantbackend.exception;

import com.spring.boot.resturantbackend.models.BundleMessage;

public class AppException extends RuntimeException {
    private final BundleMessage bundleMessage;

    public AppException(String message) {
        super(message);
        this.bundleMessage = null;
    }

    public AppException(String message, Throwable cause) {
        super(message, cause);
        this.bundleMessage = null;
    }

    public AppException(BundleMessage bundleMessage) {
        super(bundleMessage != null ? bundleMessage.getMessageEn() : null);
        this.bundleMessage = bundleMessage;
    }

    public AppException(BundleMessage bundleMessage, Throwable cause) {
        super(bundleMessage != null ? bundleMessage.getMessageEn() : null, cause);
        this.bundleMessage = bundleMessage;
    }

    public BundleMessage getBundleMessage() {
        return bundleMessage;
    }
}
