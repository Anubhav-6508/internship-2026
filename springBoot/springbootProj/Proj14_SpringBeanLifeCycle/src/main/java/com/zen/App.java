package com.zen;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;

import com.zen.sbeans.VotingMangmentSystem;

/**
 * Hello world!
 *
 */
@ComponentScan("com.zen")
@PropertySource(value = "com/zen/pf/voting.properties")
public class App {
	public static void main(String[] args) {
		System.out.println("hiii");
		AnnotationConfigApplicationContext ctx=
				new AnnotationConfigApplicationContext(App.class);
		
		VotingMangmentSystem bean = ctx.getBean(VotingMangmentSystem.class);
		System.out.println(bean.isEligibleToVote());
		ctx.close();
	}
}
