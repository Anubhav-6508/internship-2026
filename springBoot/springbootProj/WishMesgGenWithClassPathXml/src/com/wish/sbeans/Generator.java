package com.wish.sbeans;

import java.time.LocalDate;
import java.time.LocalTime;

public class Generator {
	LocalTime lt;  //Has-A Relation
//	public Generator(LocalTime lt) {
//		this.lt=lt;
//	}
	LocalDate ld;
	public LocalTime getLt() {
		return lt;
	}

	public void setLt(LocalTime lt) {
		this.lt = lt;
	}
	
	public String mesgGen(String name ) {
		LocalDate of = ld.of(2000,02, 03);
	//	of.
		int hour = lt.getHour();
		return (hour<=12)?"Good morning ":(hour<16)?"Good AfterNoon":
					(hour>=16 || hour<19)?"Good Evenning":"Good Night" ;
	}

	
}
