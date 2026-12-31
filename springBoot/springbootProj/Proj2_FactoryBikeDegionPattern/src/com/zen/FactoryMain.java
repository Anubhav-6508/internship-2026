package com.zen;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.zen.config.AppConfig;
import com.zen.factory.BikeFactory;
import com.zen.sbean.Bike;

public class FactoryMain {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Bike orderBike1 = BikeFactory.orderBike("sports");
//		Bike orderBike2 = BikeFactory.orderBike("standard");
//		Bike orderBike3 = BikeFactory.orderBike("bullet");
//		System.out.println(orderBike1.drive());
//		System.out.println(orderBike2.drive());
//		System.out.println(orderBike3.drive());
	AnnotationConfigApplicationContext ctx=
			new AnnotationConfigApplicationContext(AppConfig.class);
	BikeFactory bean = ctx.getBean(BikeFactory.class);
	Bike orderBike2 = bean.orderBike2("jhsd");
	System.out.println(orderBike2.drive());
	ctx.close();
	
	}

}
