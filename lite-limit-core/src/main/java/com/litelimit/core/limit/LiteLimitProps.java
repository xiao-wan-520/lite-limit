package com.litelimit.core.limit;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 基本配置
 */
@Data
@Component          // 后期删除
@ConfigurationProperties(prefix = "lite-limit")
public class LiteLimitProps {
    private boolean enable = true;         // 是否开启
    private String logLevel = "INFO";      // 日志等级
    private boolean autoAddController = true;      // 是否加在所有的Controller层
}
