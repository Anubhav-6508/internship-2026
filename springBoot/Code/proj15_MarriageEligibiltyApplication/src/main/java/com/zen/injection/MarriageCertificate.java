package com.zen.injection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.zen.sbeans.IMarriage;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component("mc")
public class MarriageCertificate {
	
	@Autowired
	@Qualifier("mfb")
	IMarriage iMarriage;
	
	@Value("${b.age}")
	int boyAge;
	@Value("${g.age}")
	int girlAge;
	
	
	@PostConstruct
	public void initMarriage() {
		System.out.println("MarriageCertificate.initMarriage()");
		if(boyAge<0 || girlAge<0)
			throw new IllegalAccessError("It is incorrect value");
	}
	
	public String isEligibleForCertificate() {
		String typeName = iMarriage.getClass().getSimpleName();
		
		return (iMarriage.ageLimit(boyAge, girlAge))?
					"They are Eligible for "+typeName:
					"They are not Eligible for "+typeName;
			
		
	}
	@PreDestroy
	public void destroy() {
		System.out.println("MarriageCertificate.destroy()");
		boyAge=0;
		girlAge=0;
	}
}
