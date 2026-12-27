package org.kekee.config;

import feign.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Feign configuration.
 * The old Ribbon-based LoadBalancerFeignClient with a trust-all SSL
 * context was removed in the Spring Boot 3.5 / Spring Cloud 2025.0
 * upgrade; load balancing now comes from Spring Cloud LoadBalancer
 * and TLS uses the JVM default trust store.
 */
@Configuration
public class FeignConfig {

    @Bean
    Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;
    }
}
