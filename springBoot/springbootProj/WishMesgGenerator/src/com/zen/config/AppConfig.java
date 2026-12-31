package com.zen.config;

import java.time.LocalDateTime;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.zen.sbeans.WishMesgGenClass;

@Configuration
public class AppConfig {
	
	@Bean("ldt")
	public LocalDateTime ldtConfig() {
		return LocalDateTime.now();
	}
	
	@Bean("wmg")
	public WishMesgGenClass wish() {
		return new WishMesgGenClass(ldtConfig());
	}
}
