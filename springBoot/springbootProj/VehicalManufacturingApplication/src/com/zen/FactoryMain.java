package com.zen;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.zen.config.AppConfig;
import com.zen.factory.Vehicle;

public class FactoryMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AnnotationConfigApplicationContext ctx
		=new AnnotationConfigApplicationContext(AppConfig.class); 
		Vehicle vh1=(Vehicle)ctx.getBean("vehicle");
		String engineType = vh1.engineType();
		System.out.println(engineType);
		ctx.close();
	}

}
