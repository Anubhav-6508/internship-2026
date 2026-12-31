package com.zen.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Vehicle {
	
	@Autowired
	@Qualifier("efb")
	Engine engine;

	public String car() {
		return "Car "+engine.Start();
	}
	
}
