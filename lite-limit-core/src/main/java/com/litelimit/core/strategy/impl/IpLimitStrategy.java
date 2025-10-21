package com.litelimit.core.strategy.impl;

import com.litelimit.core.limit.annotation.LiteLimit;
import com.litelimit.core.service.loader.LuaScriptLoader;
import com.litelimit.core.strategy.LimitMethod;
import com.litelimit.core.strategy.LimitStrategy;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.List;

/**
 * 根据ip限流
 */
@Component
@AllArgsConstructor
public class IpLimitStrategy implements LimitStrategy {

    private final StringRedisTemplate stringRedisTemplate;
    private final LuaScriptLoader luaScriptLoader;



    @Override
    public LimitMethod getLimitMethod() {
        return LimitMethod.LIMIT_IP;
    }

    @Override
    public boolean tryAcquire(LiteLimit limit) {
        String key;
        if ("".equals(limit.group())){
            key = getClientIp();
        } else {
            key = limit.group() + ":" + getClientIp();
        }
        return stringRedisTemplate.execute(luaScriptLoader.getHasRedisScript(),
                List.of(key), 10, 60);
    }

    private String getClientIp() {
        // 获取当前请求属性（绑定到当前线程）
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        // 从请求属性中获取 HttpServletRequest
        HttpServletRequest request = attributes.getRequest();
        // 获取 IP 地址（无代理时直接返回）
        return request.getRemoteAddr();
    }
}
