package com.adarsh.SpringECom.Aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class ValidationAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(PerformanceMoniteringAspect.class);
    @Around("execution(* com.adarsh.SpringECom.Service.ProductService.getProduct(..)) && args(postId) ")
    public Object validate(ProceedingJoinPoint jp , int postId) throws Throwable {
        if( postId < 0 ){
            LOGGER.info("PostId is negative ");
            postId = -postId;
            LOGGER.info("new value " + postId);
        }
        Object obj = jp.proceed(new Object[]{postId});
        System.out.println(obj);
        return obj;
    }

}
