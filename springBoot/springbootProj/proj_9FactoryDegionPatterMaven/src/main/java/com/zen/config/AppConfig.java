package com.zen.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "com.zen")
@PropertySource(value = "com/zen/pf/application.properties")
public class AppConfig {

}
