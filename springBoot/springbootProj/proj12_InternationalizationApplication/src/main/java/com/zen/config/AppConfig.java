package com.zen.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

@Configuration
public class AppConfig {
	
	@Bean("messageSource")
	public ResourceBundleMessageSource  rBMS() {
		ResourceBundleMessageSource rbms=
				new ResourceBundleMessageSource();
		rbms.setBasename("com/zen/pf/App");
		return rbms;
	}

}
