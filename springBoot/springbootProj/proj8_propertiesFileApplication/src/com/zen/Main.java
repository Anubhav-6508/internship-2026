package com.zen;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.zen.config.AppConfig;
import com.zen.sbean.Student;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		AnnotationConfigApplicationContext ctx=
				new AnnotationConfigApplicationContext(AppConfig.class);
		Student bean = ctx.getBean(Student.class);
		System.out.println(bean);
	}

}
