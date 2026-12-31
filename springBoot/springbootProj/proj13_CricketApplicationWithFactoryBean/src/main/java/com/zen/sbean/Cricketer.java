package com.zen.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Cricketer {
	
	@Autowired
	@Qualifier("cfb")
	Bat bat;
	@Value("${crick.run}")
    Integer run;
	
	public String mesg() {
		return bat.run() +" "+ run +" Run....";
	}
	
}
