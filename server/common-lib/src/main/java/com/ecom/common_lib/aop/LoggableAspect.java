package com.ecom.common_lib.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.slf4j.MDC;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggableAspect {

    @Around("@annotation(com.ecom.common_lib.aop.Loggable)")
    public Object logMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String className = signature.getDeclaringTypeName();
        String methodName = signature.getName();
        Object[] args = joinPoint.getArgs();

        // Lấy traceId từ MDC
        String traceId = MDC.get("traceId");
        if (traceId == null || traceId.isBlank()) {
            // fallback nếu chưa có traceId
            traceId = java.util.UUID.randomUUID().toString();
            MDC.put("traceId", traceId);
        }

        // Log method entry có traceId
        log.info("[{}] Enter {}.{} with args={}", traceId, className, methodName, Arrays.toString(args));

        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - startTime;

            // Log method exit
            log.info("[{}] Exit {}.{} returned={} ({}ms)", traceId, className, methodName, result, duration);

            return result;
        } catch (Throwable ex) {
            long duration = System.currentTimeMillis() - startTime;

            // Log exception
            log.error("[{}] Exception in {}.{} after {}ms: {}", traceId, className, methodName, duration, ex.getMessage(), ex);
            throw ex;
        }
    }
}

