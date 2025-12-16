// config/LoggingConfig.java
package com.example.demo.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingConfig {
    
    @Around("execution(* com.example.demo.controller..*(..))")
    public Object logControllerMethods(ProceedingJoinPoint joinPoint) throws Throwable {
        HttpServletRequest request = 
            ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();
        
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        Object[] args = joinPoint.getArgs();
        
        log.info(">>> {}.{}() - URI: {}, Args: {}", 
            className, methodName, request.getRequestURI(), Arrays.toString(args));
        
        try {
            Object result = joinPoint.proceed();
            log.info("<<< {}.{}() - Успешно", className, methodName);
            return result;
            
        } catch (Exception e) {
            log.error("!!! {}.{}() - Алдаа: {}", className, methodName, e.getMessage(), e);
            throw e;
        }
    }
    
    @Around("execution(* com.example.demo.service..*(..))")
    public Object logServiceMethods(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        
        log.debug(">>> Сервис дуудагдаж байна: {}.{}", className, methodName);
        
        long startTime = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - startTime;
            log.debug("<<< Сервис дууссан: {}.{} - {}ms", 
                className, methodName, executionTime);
            return result;
            
        } catch (Exception e) {
            long executionTime = System.currentTimeMillis() - startTime;
            log.error("!!! Сервис алдаа: {}.{} - {}ms - {}", 
                className, methodName, executionTime, e.getMessage(), e);
            throw e;
        }
    }
}