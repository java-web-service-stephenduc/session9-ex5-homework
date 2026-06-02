package com.re.ex.aspect;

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

    @AfterThrowing(pointcut = "execution(* com.re.ex.*(..))", throwing = "ex")
    public void logSystemFailure(Exception ex) {
        try {
            MDC.put("requestId", UUID.randomUUID().toString());
            logger.error("System failure detected in OrderService", ex);
        } finally {
            MDC.clear();
        }
    }
}

