package com.re.ss12b1.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Before("execution(* com.re.ss12b1.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        log.info("BEFORE Controller - Method: {} - Args: {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(
            pointcut = "execution(* com.re.ss12b1.service.*.*(..))",
            returning = "result"
    )
    public void logAfterReturningService(JoinPoint joinPoint, Object result) {
        log.info("AFTER RETURNING Service - Method: {} - Result: {}",
                joinPoint.getSignature().getName(),
                result);
    }

    @Around("execution(* com.re.ss12b1.controller.*.*(..))")
    public Object logAroundController(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        log.info("AROUND Controller - Method: {} - Time: {} ms",
                joinPoint.getSignature().getName(),
                end - start);

        return result;
    }
}
