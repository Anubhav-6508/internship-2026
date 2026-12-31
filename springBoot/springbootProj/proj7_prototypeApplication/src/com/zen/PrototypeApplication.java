package com.zen;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.zen.config.AppConfig;
import com.zen.sbean.WishMesgGen;

public class PrototypeApplication {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx=
				new AnnotationConfigApplicationContext(AppConfig.class);
		WishMesgGen wmg1=(WishMesgGen) ctx.getBean("wish");
		WishMesgGen wmg2=(WishMesgGen) ctx.getBean("wish");
		String mesg = wmg1.mesg();
		System.out.println(mesg);
		System.out.println(wmg1.hashCode()==wmg2.hashCode());
	}
}
