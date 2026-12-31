package com.zen.factory;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.zen.sbean.ElectricEngine;
import com.zen.sbean.Engine;
import com.zen.sbean.PetrolEngine;


@Component("efb")
public class EngineFactoryBean implements FactoryBean<Engine>{

	@Value("${engine.sbeans}")
	private String sbeans;
	
	@Override
	public @Nullable Engine getObject() throws Exception {
		
		return switch(sbeans) {
			case "EE"->new ElectricEngine();
			case "PE"->new PetrolEngine();
			default -> throw new IllegalArgumentException("please give correct spring bean");
		};
		
		
		
	}

	@Override
	public @Nullable Class<?> getObjectType() {
		// TODO Auto-generated method stub
		return Engine.class;
	}

}
