package com.zen.config;

import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

@Configuration
@ComponentScan("com.zen")
@PropertySource("classpath:application.properties")
public class AppConfig {
	@Autowired
	Environment env;
	
	@Bean
	public JavaMailSender jms() {
		JavaMailSenderImpl jmsi=new JavaMailSenderImpl();
		jmsi.setHost(env.getProperty("spring.mail.host"));
		jmsi.setPort(env.getProperty("spring.mail.port",Integer.class));
		jmsi.setUsername(env.getProperty("spring.mail.username"));
		jmsi.setUsername(env.getProperty("spring.mail.password"));
		Properties jmp = jmsi.getJavaMailProperties();
		 
		return jmsi;
	}
}
