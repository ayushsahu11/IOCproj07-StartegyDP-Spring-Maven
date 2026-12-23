package com.ayush.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ayush.config.AppConfig;
import com.ayush.sbeans.Driver;

public class SpringDPTest {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		
		Driver driver = ctx.getBean("driver",Driver.class);
		
		driver.drive();
	}
}
