package com.example.bookaop.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.bookaop.controller.*.*(..))")
    public void logBefore(org.aspectj.lang.JoinPoint joinPoint) {

        System.out.println("[BEFORE] Method: "
                + joinPoint.getSignature().getName());

        System.out.println("[BEFORE] Arguments: "
                + Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(
            pointcut = "execution(* com.example.bookaop.service.*.*(..))",
            returning = "result"
    )
    public void logAfterReturning(org.aspectj.lang.JoinPoint joinPoint,
                                  Object result) {

        System.out.println("[AFTER RETURNING] Method: "
                + joinPoint.getSignature().getName());

        System.out.println("[AFTER RETURNING] Result: "
                + result);
    }

    @Around("execution(* com.example.bookaop.controller.*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint)
            throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        System.out.println("[AROUND] "
                + joinPoint.getSignature().getName()
                + " executed in "
                + (end - start)
                + " ms");

        return result;
    }
}
