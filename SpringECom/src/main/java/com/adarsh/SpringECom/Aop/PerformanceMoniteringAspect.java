package com.adarsh.SpringECom.Aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PerformanceMoniteringAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(PerformanceMoniteringAspect.class);
    @Around("execution(* com.adarsh.SpringECom.Service.ProductService.*(..))")
    public Object checkTime(ProceedingJoinPoint jp) throws Throwable {
        long t1 = System.currentTimeMillis();
        Object obj = jp.proceed();
        long t2 = System.currentTimeMillis();
        long time = t2-t1;
        LOGGER.info( "Time taken By " + jp.getSignature().getName() + " "  + String.valueOf(time));
        return obj;
    }
}
