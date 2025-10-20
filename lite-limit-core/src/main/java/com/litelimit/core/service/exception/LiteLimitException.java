package com.litelimit.core.service.exception;

/**
 * 异常类
 */
public class LiteLimitException extends RuntimeException {

    public LiteLimitException(String message) {
        super(message);
    }

    public LiteLimitException(String message, Throwable cause) {
        super(message, cause);
    }
}
