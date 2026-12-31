package com.zen;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.zen.factory.FlipkartFactory;
import com.zen.injection.Flipkart;

@Configuration
@ComponentScan("com.zen")
public class MainCourier {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx=
				new AnnotationConfigApplicationContext(MainCourier.class);
		FlipkartFactory bean2 = ctx.getBean(FlipkartFactory.class);
		Flipkart bean = bean2.getInstance("DTDC");
		String str[]= {"mobile","pen"};
		double price[]= {20000.2,100};
		String shopping = bean.shopping(str, price);
		System.out.println(shopping);
	}
}
