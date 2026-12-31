package com.zen.factory;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.zen.sbean.Bike;

@Component
public class BikeFactory {
	
	@Autowired
     Map<String, Bike> hm;
//	static Bike bike;
//	public static Bike orderBike(String type) {
//		if(type.equalsIgnoreCase("bullet")) {
//			bike=new Bullet();
//		}else if(type.equalsIgnoreCase("standard")) {
//			bike=new StandardBike();
//		}else if(type.equalsIgnoreCase("Sports")) {
//			bike=new SportsBike();
//		}else {
//			throw new IllegalArgumentException();
//		}
//		return bike;
//	}
	
	

	public  Bike orderBike2(String type) {
		Optional<Bike> of= Optional.ofNullable(hm.get(type));
		
		if(of.isPresent()) {
			return of.get();
		}
	throw new IllegalArgumentException("Wrong Bean Id ");
		//return null;
	}
	
}
