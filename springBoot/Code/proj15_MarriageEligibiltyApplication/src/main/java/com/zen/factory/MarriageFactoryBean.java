package com.zen.factory;

import java.util.Map;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.zen.sbeans.IMarriage;

@Component("mfb")
public class MarriageFactoryBean implements FactoryBean<IMarriage>{
	
	
	@Value("${marriage.sbeans}")
	String ImarriageSbeans;
	
	
	@Autowired
	Map<String, IMarriage> map;
	@Override
	public @Nullable IMarriage getObject() throws Exception {
		// TODO Auto-generated method stub
		return Optional.ofNullable(map.get(ImarriageSbeans)).
				orElseThrow(IllegalAccessError::new);
	}
	
	@Override
	public @Nullable Class<?> getObjectType() {
		// TODO Auto-generated method stub
		return IMarriage.class;
	}
	
	

}
