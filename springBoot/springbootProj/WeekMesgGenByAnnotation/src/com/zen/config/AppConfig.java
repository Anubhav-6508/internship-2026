package com.zen.config;

import java.time.LocalDate;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.zen")
public class AppConfig {

	@Bean("ld")
	public LocalDate ldConfig() {
		return LocalDate.now();
	}
}
