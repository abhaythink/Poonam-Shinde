package com;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class Aspectt {
	@Before("execution(* com.Service.AOPservice.save(..))")
	public void before(JoinPoint joinPoint) {
		System.out.println("Before calling method:" + joinPoint);
	}

	@After("execution(* com.Service.AOPservice.getall(..))")
	public void after(JoinPoint joinPoint) {
		System.out.println("After calling Method:" + joinPoint);
	}
}
