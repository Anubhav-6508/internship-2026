package com.zen.sbeans;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component("sf")
public class SeasonFinder {

	LocalDate localDate;

	public SeasonFinder() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Autowired
	public void setLocalDate(LocalDate localDate) {
		this.localDate = localDate;
	}
	
	public String finder() {
		int dayOfMonth = localDate.getDayOfMonth();
		if(dayOfMonth>10 || dayOfMonth<3) {
			return "Winter Season";
		}else if(dayOfMonth>=3 || dayOfMonth<6) {
			return "Summer season";
		}
		return "rainy season";
	}

	
	  
	
	
}
