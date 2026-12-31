package com.zen;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.zen.config.AppConfig;
import com.zen.sbeans.MesgGenerator;

public class WeekMesgWishGenApplication {

	public static void main(String[] args) {
		
		ApplicationContext
		ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		MesgGenerator bean = ctx.getBean(MesgGenerator.class);
		IO.println(bean.mesg());
      
	}

}
