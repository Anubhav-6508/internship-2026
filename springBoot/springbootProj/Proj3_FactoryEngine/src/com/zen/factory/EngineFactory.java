package com.zen.factory;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.zen.sbeans.Engine;

@Component
public class EngineFactory {
	
	@Autowired
	Map<String, Engine> map;
	public Engine  orderEngine(String eng) {
		 Optional<Engine> ofNullable = Optional.ofNullable(map.get(eng));
		 if(ofNullable.isPresent()) {
			 return ofNullable.get();
		 }
		 throw new IllegalArgumentException("Give Correct Bean Id...");
	}

}
