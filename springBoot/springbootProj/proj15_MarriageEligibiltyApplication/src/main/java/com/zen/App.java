package com.zen;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import com.zen.injection.MarriageCertificate;

/**
 * Hello world!
 */
@Configuration
@ComponentScan("com.zen")
@PropertySource("com/zen/pf/marriage.properties")
public class App {
    public static void main(String[] args) {
    	AnnotationConfigApplicationContext ctx= new 
        		AnnotationConfigApplicationContext(App.class);
        MarriageCertificate bean = ctx.getBean(MarriageCertificate.class);
        	String eligibleForCertificate = bean.isEligibleForCertificate();
        	System.out.println(eligibleForCertificate);
          ctx.close(); 
        }
}
