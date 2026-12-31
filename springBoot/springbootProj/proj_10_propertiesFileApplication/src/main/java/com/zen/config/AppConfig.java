package com.zen.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;

@ComponentScan("com.zen")
@PropertySource(value = "com/zen/pf/std.properties")
public class AppConfig {

}
