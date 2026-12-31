package com.zen.sbean;

import org.springframework.stereotype.Component;

@Component("bullet")
public class Bullet implements Bike {

	@Override
	public String drive() {
		// TODO Auto-generated method stub
		return "I am going drive Bullet.......";
	}

}
