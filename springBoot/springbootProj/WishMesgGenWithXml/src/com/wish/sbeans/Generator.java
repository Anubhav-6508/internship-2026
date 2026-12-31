package com.wish.sbeans;

import java.time.LocalTime;

public class Generator {
	LocalTime lt;
	public Generator(LocalTime lt) {
		this.lt=lt;
	}
	
	public String mesgGen(String name ) {
		int hour = lt.getHour();
		return (hour<=12)?"Good morning ":(hour<16)?"Good AfterNoon":
					(hour>=16 || hour<19)?"Good Evenning":"Good Night" ;
	
		
	}
}
