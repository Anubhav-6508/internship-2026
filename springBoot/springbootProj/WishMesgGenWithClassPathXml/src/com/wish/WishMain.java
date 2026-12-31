package com.wish;

import org.springframework.beans.BeansException;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.wish.sbeans.Generator;

public class WishMain {

	public static void main(String[] args) {
		try (// TODO Auto-generated method stub
	ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/wish/config/appConfig.xml")) {
		Generator bean = ctx.getBean(Generator.class,"gen");
	      String mesgGen = bean.mesgGen("AJ");
	      IO.println(mesgGen);
	} catch (BeansException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}

}
