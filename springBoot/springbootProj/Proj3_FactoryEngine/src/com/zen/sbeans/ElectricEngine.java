package com.zen.sbeans;

import org.springframework.stereotype.Component;

@Component("electric")
public class ElectricEngine implements Engine {

	@Override
	public String start() {
		// TODO Auto-generated method stub
		return "I am in ElectricEngine";
	}

}
