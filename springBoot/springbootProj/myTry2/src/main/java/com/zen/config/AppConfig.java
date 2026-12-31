package com.zen.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages = "com.zen")
public class AppConfig {
	
	@Bean
	DataSource dataSourceconfig() {
		DriverManagerDataSource dmds=new DriverManagerDataSource();
		dmds.setDriverClassName("oracle.jdbc.OracleDriver");
		dmds.setUrl("jdbc:oracle:thin:@localhost:1521:XE");
		dmds.setUsername("system");
		dmds.setPassword("system");
		return dmds;
	}
	
	@Bean
	public JdbcTemplate jdbcTemplateConfig() {
		return new JdbcTemplate(dataSourceconfig());
	}

}
