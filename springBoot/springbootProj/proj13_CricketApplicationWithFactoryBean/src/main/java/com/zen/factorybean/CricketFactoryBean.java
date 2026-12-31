package com.zen.factorybean;

import java.util.Map;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.zen.sbean.Bat;

@Component("cfb")
public class CricketFactoryBean implements FactoryBean<Bat> {

	@Value("${crick.qu}")
	String sbeans;
	
	@Autowired
	Map<String, Bat> map;
	
	/*
	 * @Override public @Nullable Bat getObject() throws Exception { // TODO
	 * Auto-generated method stub
	 * 
	 * return switch (sbeans) { case "mrf" -> new MRF_Bat(); case "ss" -> new
	 * SS_Bat(); default -> throw new
	 * IllegalArgumentException("give Correct Bean id"); };
	 * 
	 * }
	 */
	
	

	@Override
	public @Nullable Class<?> getObjectType() {
		// TODO Auto-generated method stub
		return Bat.class;
	}

	@Override
	public @Nullable Bat getObject() throws Exception {
		// TODO Auto-generated method stub
		Optional<Bat> ofNullable = Optional.ofNullable(map.get(sbeans));
		return ofNullable.orElseThrow(()->new IllegalAccessException("give Correct BeanId"));
	}

}
