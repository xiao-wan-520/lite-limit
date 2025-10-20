package com.litelimit.core.strategy;

/**
 * 限流策略接口
 */
public interface LimitStrategy {

    LimitMethod getLimitMethod();

}
