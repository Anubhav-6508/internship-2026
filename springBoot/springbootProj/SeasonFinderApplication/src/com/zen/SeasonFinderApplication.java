package com.zen;

import org.springframework.beans.BeansException;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.zen.sbeans.SeasonFinder;

public class SeasonFinderApplication {
	public static void main(String[] args) {
		try (
			ClassPathXmlApplicationContext ctx = new 
				ClassPathXmlApplicationContext("com/zen/config/appconfig.xml")) {
			SeasonFinder bean1= (SeasonFinder)ctx.getBean("sf");
			String finder = bean1.finder();
			System.out.println(finder);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
