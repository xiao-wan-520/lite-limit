package com.litelimit.core.service.exception;

/**
 * lua加载异常抛出
 */
public class LuaLoadException extends RuntimeException {
    public LuaLoadException() {
        super();
    }

    public LuaLoadException(String message) {
        super(message);
    }

    public LuaLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}
