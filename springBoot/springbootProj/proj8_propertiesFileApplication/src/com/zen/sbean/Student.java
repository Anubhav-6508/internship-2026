package com.zen.sbean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	@Value("${std.sid}")
	int sid;
	@Value("${std.sname}")
	String sname;
	@Value("${std.address}")
	String address;
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + sname + ", address=" + address + "]";
	}
	
}
