package com.zen.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;

@Configuration
@ComponentScan("com.zen")
@ImportResource(value = "com/zen/xmlConfig/AppConfig.xml")
//@PropertySource(value = "com/zen/pf/crickter.properties")
public class AppConfig {
   

}
