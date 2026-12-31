package com.zen;

import java.util.Locale;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.zen.config.AppConfig;
import com.zen.sbean.Vehicle;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        AnnotationConfigApplicationContext
        ctx=new AnnotationConfigApplicationContext(AppConfig.class);
        Scanner sc=new Scanner(System.in);
       // System.out.println("Enter language code :: ");
        //String lang=sc.next(); 
        String lang="te";
       // System.out.println("Enter country code :: ");
        //String country=sc.next();
        String country="IN";
        System.out.println(
        	    ctx.containsBean("messageSource")
        	);
        Locale l= Locale.of(lang, country);
      //  ctx.getMessage("welcome.mesg", l)
        System.out.println("Bean found: "
                + ctx.containsBean("messageSource"));
       String message = ctx.getMessage("welcome.mesg", null, l);
       System.out.println(message);
       
       System.out.println("==================================");
       
       Vehicle bean = ctx.getBean(Vehicle.class);
       System.out.println(bean.car());
       
       
       
    }
    
}
