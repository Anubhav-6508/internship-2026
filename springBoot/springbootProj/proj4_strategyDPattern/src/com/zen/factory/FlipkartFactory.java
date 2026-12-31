package com.zen.factory;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.zen.comp.Courier;
import com.zen.injection.Flipkart;

@Component
public class FlipkartFactory {
	
	@Autowired
	Map<String,Courier> map;
	
	@Autowired
	Flipkart flip;
	
	public Flipkart getInstance(String mesg) {
		  Optional<Courier> ofNullable = Optional.ofNullable( map.get(mesg));
		  if(ofNullable.isPresent()) {
			 flip.setCourier(ofNullable.get());
			  return flip;
		  }
		  throw new IllegalArgumentException("Add Correct bean Id");
	}

}
