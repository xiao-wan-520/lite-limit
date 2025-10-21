package com.litelimit.core.service.exception;

/**
 * 异常类: 当被限流时抛出
 */
public class LiteLimitException extends RuntimeException {

    public LiteLimitException(String message) {
        super(message);
    }

    public LiteLimitException(String message, Throwable cause) {
        super(message, cause);
    }
}
