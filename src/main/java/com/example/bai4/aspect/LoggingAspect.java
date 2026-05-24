package com.example.bai4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @AfterThrowing(pointcut = "execution(* com.example.bai4.service.*.*(..))", throwing = "ex")
    public void logException(JoinPoint jp, Exception ex) {
        String method = jp.getSignature().toShortString();
        System.err.println("[SECURITY LOG] Exception in " + method + " : " + ex.getMessage());
    }
}
