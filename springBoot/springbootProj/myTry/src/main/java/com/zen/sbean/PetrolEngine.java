package com.zen.sbean;

import org.springframework.stereotype.Component;

@Component("PE")
public class PetrolEngine implements Engine{

	@Override
	public String Start() {
		// TODO Auto-generated method stub
		return "Petrol Engine Start";
	}

}
