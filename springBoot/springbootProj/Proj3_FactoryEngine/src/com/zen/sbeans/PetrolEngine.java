package com.zen.sbeans;

import org.springframework.stereotype.Component;

@Component("petrol")
public class PetrolEngine implements Engine {

	@Override
	public String start() {
		// TODO Auto-generated method stub
		return "I am in PetrolEngine";
	}

}
