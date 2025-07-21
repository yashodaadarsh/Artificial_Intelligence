package com.adarsh.SpringECom.Aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggerAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoggerAspect.class);

    @Before("execution(* com.adarsh.SpringECom.Service.ProductService.*(..))")
    public void logMethodCall(JoinPoint jp){
        LOGGER.info("Method called" + jp.getSignature().getName() );
    }
}
