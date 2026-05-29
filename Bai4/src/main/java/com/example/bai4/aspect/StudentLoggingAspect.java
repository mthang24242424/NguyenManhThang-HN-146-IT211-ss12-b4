package com.example.bai4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class StudentLoggingAspect {
    private static final Logger logger = LoggerFactory.getLogger(StudentLoggingAspect.class);

    @Before("execution(* com.example.bai4.controller..*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        logger.info(
                "AOP Before - method: {}, args: {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs())
        );
    }

    @AfterThrowing(pointcut = "execution(* com.example.bai4.service..*(..))", throwing = "exception")
    public void logAfterServiceThrows(JoinPoint joinPoint, Throwable exception) {
        logger.warn(
                "AOP AfterThrowing - method: {}, exception: {}",
                joinPoint.getSignature().getName(),
                exception.getMessage()
        );
    }

    @Around("execution(* com.example.bai4.controller..*(..))")
    public Object logControllerExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        try {
            return joinPoint.proceed();
        } finally {
            long duration = System.currentTimeMillis() - startTime;
            logger.info(
                    "AOP Around - method: {}, execution time: {} ms",
                    joinPoint.getSignature().getName(),
                    duration
            );
        }
    }
}
