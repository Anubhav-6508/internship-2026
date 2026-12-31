package com.zen.factory;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class DieselEngine implements Engine{

	@Override
	public String type() {
		// TODO Auto-generated method stub
		return "DieselEngine";
	}

}
