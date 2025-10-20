package com.litelimit.core.strategy.impl;

import com.litelimit.core.strategy.LimitMethod;
import com.litelimit.core.strategy.LimitStrategy;
import org.springframework.stereotype.Component;

/**
 * 根据ip限流
 */
@Component
public class IpLimitStrategy implements LimitStrategy {

    @Override
    public LimitMethod getLimitMethod() {
        return LimitMethod.LIMIT_IP;
    }
}
