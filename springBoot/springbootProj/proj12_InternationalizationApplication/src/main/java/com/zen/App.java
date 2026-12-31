package com.zen;

import java.util.Locale;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.zen.config.AppConfig;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        AnnotationConfigApplicationContext ctx=new
        		AnnotationConfigApplicationContext(AppConfig.class);	
        String lang=IO.readln("Enter your Language : ");
        String country=IO.readln("Enter your Country : ");
     
        Locale of = Locale.of(lang, country);
        
        String message = ctx.getMessage("welcome.mesg",null, of);
        System.out.println(message);
        
    }
}
