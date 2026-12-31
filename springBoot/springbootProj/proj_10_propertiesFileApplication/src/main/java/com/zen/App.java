package com.zen;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.zen.config.AppConfig;
import com.zen.sbean.Student;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        AnnotationConfigApplicationContext ctx=
        		new AnnotationConfigApplicationContext(AppConfig.class);
        Student bean = ctx.getBean(Student.class);
        System.out.println(bean);
    }
}
