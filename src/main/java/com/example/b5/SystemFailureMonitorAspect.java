package com.example.b5;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
public class SystemFailureMonitorAspect {

    private static final Logger logger = LoggerFactory.getLogger(SystemFailureMonitorAspect.class);

    @AfterThrowing(pointcut = "execution(* com.example.b5.OrderService.*(..))", throwing = "ex")
    public void logAfterThrowing(Exception ex) {
        try {
            String requestId = UUID.randomUUID().toString();
            MDC.put("requestId", requestId);

            logger.error("System Failure Detected: {}", ex.getMessage(), ex);
        } finally {
            MDC.clear(); // remove all MDC properties
            // or MDC.remove("requestId") if we want to be specific
        }
    }
}

