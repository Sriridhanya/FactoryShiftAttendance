package com.examly.springapp.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private final Logger log = LoggerFactory.getLogger(this.getClass());

    /**
     * Pointcut that matches all repositories, services and controllers.
     */
    @Pointcut("within(com.examly.springapp.repository.*) || within(com.examly.springapp.service.*) || within(com.examly.springapp.controller.*)")
    public void applicationPackagePointcuts() {
        // Method is empty as this is just a Pointcut, the implementations are in the advices.
    }

    /**
     * Advice that logs methods throwing exceptions.
     */
    @AfterThrowing(pointcut = "applicationPackagePointcuts()", throwing = "error")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable error) {
        log.error("Exception in {}.{}() with cause = '{}' and exception {}", joinPoint.getSignature().getDeclaringType().getSimpleName(),
            joinPoint.getSignature().getName(), error.getCause() != null ? error.getCause() : "NULL", error.getMessage());
    }

    /**
     * Around advice that logs the entry, exit, arguments, and execution time of a method.
     */
    @Around("applicationPackagePointcuts()")
    public Object profileAllMethods(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        String className = proceedingJoinPoint.getSignature().getDeclaringType().getSimpleName();
        String methodName = proceedingJoinPoint.getSignature().getName();
        
        log.info(">>>> Entry: {}.{}() with arguments: {}", className, methodName, Arrays.toString(proceedingJoinPoint.getArgs()));

        Object result = proceedingJoinPoint.proceed();

        long endTime = System.currentTimeMillis();
        log.info("<<<< Exit: {}.{}() with result: {} | Execution time: {} ms", className, methodName, result, (endTime - startTime));

        return result;
    }
}
