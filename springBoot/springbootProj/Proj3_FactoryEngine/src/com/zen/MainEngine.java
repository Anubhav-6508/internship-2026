package com.zen;

import org.springframework.beans.BeansException;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.zen.config.AppConfig;
import com.zen.factory.EngineFactory;
import com.zen.sbeans.Engine;


public class MainEngine {

	public static void main(String[] args) {
		try (// TODO Auto-generated method stub
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class)) {
			EngineFactory bean = ctx.getBean(EngineFactory.class);
			 Engine orderEngine = bean.orderEngine("disealEngine"); 
			 System.out.println(orderEngine.start());
		} catch (BeansException |IllegalArgumentException e ) {
			// TODO Auto-generated catch block
			IO.println(e.getMessage());
		}
	}

}
