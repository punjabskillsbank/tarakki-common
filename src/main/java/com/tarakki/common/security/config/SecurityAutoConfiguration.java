package com.tarakki.common.security.config;

import com.tarakki.common.security.AccessChecker;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.context.SecurityContextHolder;

@AutoConfiguration
@ConditionalOnClass(SecurityContextHolder.class)
public class SecurityAutoConfiguration {

    @Bean(name = "access")
    @ConditionalOnMissingBean(name = "access")
    public AccessChecker accessChecker() {
        return new AccessChecker();
    }
}
