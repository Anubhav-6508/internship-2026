package com.zen.sbean;

import org.springframework.stereotype.Component;

@Component
public class StandardBike implements Bike {

	@Override
	public String drive() {
		// TODO Auto-generated method stub
		return "I am Going drive Hero Honda..";
	}

}
