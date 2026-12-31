package com.zen;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.zen.config.AppConfig;
import com.zen.sbeans.WishMesgGenClass;

public class WishGenerator {

	public static void main(String[] args) {
		try(AnnotationConfigApplicationContext ctx=
				new AnnotationConfigApplicationContext(AppConfig.class)){
		
			WishMesgGenClass bean = ctx.getBean(WishMesgGenClass.class,"wmg");
			String generator = bean.generator("Anitha");
			System.out.println(generator);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
