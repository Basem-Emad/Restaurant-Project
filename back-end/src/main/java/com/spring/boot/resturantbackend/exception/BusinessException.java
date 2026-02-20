package com.spring.boot.resturantbackend.exception;

import com.spring.boot.resturantbackend.models.BundleMessage;

public class BusinessException extends AppException {
    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(BundleMessage bundleMessage) {
        super(bundleMessage);
    }
}
