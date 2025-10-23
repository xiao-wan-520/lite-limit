package com.litelimit.core.strategy.core;

import com.litelimit.core.limit.annotation.LiteLimit;

public interface LimitStrategy {

    LimitMethod getLimitMethod();

    boolean tryAcquire(LiteLimit limit);
}
