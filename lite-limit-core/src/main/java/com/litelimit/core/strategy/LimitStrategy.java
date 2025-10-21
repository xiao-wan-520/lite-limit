package com.litelimit.core.strategy;

import com.litelimit.core.limit.annotation.LiteLimit;

/**
 * 限流策略接口
 */
public interface LimitStrategy {

    LimitMethod getLimitMethod();

    boolean tryAcquire(LiteLimit limit);
}
