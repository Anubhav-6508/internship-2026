package com.zen;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.zen.sbean.WishMesgGen;

public class SingletonScopeApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ClassPathXmlApplicationContext ctx=new 
				ClassPathXmlApplicationContext("com/zen/config/appConfig.xml");
		WishMesgGen wmg1=(WishMesgGen)ctx.getBean("wmg");
		WishMesgGen wmg2=(WishMesgGen)ctx.getBean("wmg");
		String wish = wmg1.wish();
		System.out.println(wish);
		System.out.println(wmg1.hashCode());
		System.out.println(wmg2.hashCode());
		System.out.println(wmg1.hashCode()==wmg2.hashCode());
		ctx.close();
	}

}
