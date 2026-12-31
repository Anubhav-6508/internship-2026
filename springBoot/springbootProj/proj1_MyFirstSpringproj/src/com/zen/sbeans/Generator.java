package com.zen.sbeans;

import java.time.LocalDateTime;

public class Generator {
	LocalDateTime ldt;

	public Generator(LocalDateTime ldt) {
		super();
		this.ldt = ldt;
	}
	
	public String mesg(String name) {
		int hour = ldt.getHour();
		if(hour<12) {
			return "Good Morning : "+name;
		}else if(hour>12 || hour<4) {
			return "Good Afternoon : "+name;
		}else if(hour>=4 || hour<=7) {
			return "Good Evenning : "+name;
		}
		return "Good Night "+ name;
	}
}
