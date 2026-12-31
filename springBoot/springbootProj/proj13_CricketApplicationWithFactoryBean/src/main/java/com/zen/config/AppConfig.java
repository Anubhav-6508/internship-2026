package com.zen.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("com.zen")
@PropertySource(value = "com/zen/pf/crickter.properties")
public class AppConfig {
   

}
