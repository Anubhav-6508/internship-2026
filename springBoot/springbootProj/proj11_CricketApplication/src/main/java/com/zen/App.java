package com.zen;

import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.Environment;

import com.zen.config.AppConfig;
import com.zen.env.MyDemo;
import com.zen.sbean.Cricketer;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		System.out.println("Hello World!");
		AnnotationConfigApplicationContext ctx=
				new AnnotationConfigApplicationContext(AppConfig.class);
		Cricketer bean = ctx.getBean(Cricketer.class);
		MyDemo bean2 = ctx.getBean(MyDemo.class);
		String mesg = bean.mesg();
		System.out.println(mesg);
		bean2.getInfo();
		
	}
}
