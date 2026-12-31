package com.zen.sbean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	@Value("${s.sid}")
	Integer sId;
	@Value("${s.name}")
	String name;
	@Override
	public String toString() {
		return "Student [sId=" + sId + ", name=" + name + "]";
	}
	
}
