package com.example.bt1.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.bt1.controller..*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        System.out.println("[@Before Controller] Method: " + joinPoint.getSignature().getName()
                + " | Args: " + Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "execution(* com.example.bt1.service..*(..))", returning = "result")
    public void logAfterReturningService(org.aspectj.lang.JoinPoint joinPoint, Object result) {
        System.out.println("[@AfterReturning Service] Method: " + joinPoint.getSignature().getName()
                + " | Result: " + result);
    }

    @Around("execution(* com.example.bt1.controller..*(..))")
    public Object logAroundController(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long elapsed = System.currentTimeMillis() - start;
        System.out.println("[@Around Controller] Method: " + joinPoint.getSignature().getName()
                + " | Execution time: " + elapsed + " ms");
        return result;
    }
}
