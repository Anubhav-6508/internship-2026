package com.zen;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.zen.config.AppConfig;
import com.zen.sbean.Cricketer;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		System.out.println("Hello World!");
		try (AnnotationConfigApplicationContext ctx=
				new AnnotationConfigApplicationContext(AppConfig.class)){
		Cricketer bean = ctx.getBean(Cricketer.class);
		String mesg = bean.mesg();
		System.out.println(mesg);
		}catch(Exception e) {
			IO.println(e.getMessage());
		}
	}
}
