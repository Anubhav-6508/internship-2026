package com.zen.config;

import java.time.LocalDateTime;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("com.zen")
@PropertySource(value = "com/zen/pf/application.properties")
public class AppConfig {
	@Bean
      public LocalDateTime ldtConfig() {
    	  return LocalDateTime.now();
      }
}
