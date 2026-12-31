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
	public DataSource dsConfig() {
		DriverManagerDataSource dmds = new DriverManagerDataSource();
		dmds.setDriverClassName("oracle.jdbc.driver.OracleDriver");
		dmds.setUrl("jdbc:oracle:thin:@localhost:1521:XE");
		dmds.setUsername("system");
		dmds.setPassword("system");
		return dmds;

	}
	
	@Bean
	public JdbcTemplate jtempConfig(DataSource dataSource) {
		return new JdbcTemplate(dataSource);
	}

}
