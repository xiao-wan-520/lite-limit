package com.litelimit.core.strategy;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 限流的方式：根据什么限流
 */
@Getter
@AllArgsConstructor
public enum LimitMethod {

    LIMIT_IP("ip");               // 根据ip限流

    private final String method;
}
