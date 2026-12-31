package com.zen.env;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
	public class MyDemo {
		@Autowired
		Environment environment;
		
		
		public void getInfo() {
			@Nullable
			String property = environment.getProperty("crick.run");
			System.out.println(property);
		}
	
	}
