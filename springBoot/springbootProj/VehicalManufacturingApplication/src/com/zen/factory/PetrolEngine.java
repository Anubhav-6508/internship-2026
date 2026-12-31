package com.zen.factory;

import org.springframework.stereotype.Component;

@Component
public class PetrolEngine implements Engine{

	@Override
	public String type() {
		// TODO Auto-generated method stub
		return "PetrolEngine";
	}

}
