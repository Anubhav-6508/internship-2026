package com.zen.sbean;

import org.springframework.stereotype.Component;

@Component("EE")
public class ElectricEngine implements Engine {

	@Override
	public String Start() {
		// TODO Auto-generated method stub
		return "Electric Engine Started ..";
	}

}
