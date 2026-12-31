package com.zen.sbeans;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("mg")
public class MesgGenerator {
	LocalDate ld;

	@Autowired
	public MesgGenerator( LocalDate ld) {
		super();
		this.ld = ld;
	}
	
	public String mesg() {
		int value = ld.getDayOfWeek().getValue();
		return (value<=5)?"Happy WeekDay":
			"Happy Weekend..";
	}
	
}
