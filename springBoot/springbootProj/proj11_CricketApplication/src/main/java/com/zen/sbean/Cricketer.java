package com.zen.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Cricketer {
	
   @Value("${crick.qu}")
	String child;
	
	//@Qualifier("crick.qu")
	//@Qualifier(@Value())
   //@Value("${crick.qu}")
	//  @Qualifier()
	@Autowired
	//@Qualifier("cbat")
	@Qualifier(child)
	Bat bat;
	@Value("${crick.run}")
    Integer run;
	
	public String mesg() {
		return bat.run() +" "+ run +" Run....";
	}
	
}
