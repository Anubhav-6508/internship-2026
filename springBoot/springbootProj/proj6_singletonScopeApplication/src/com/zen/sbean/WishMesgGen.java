package com.zen.sbean;

import java.time.LocalDateTime;

public class WishMesgGen {

	LocalDateTime ldt;

	public void setLdt(LocalDateTime ldt) {
		this.ldt = ldt;
	}
	
	public String wish() {
		int hour = ldt.getHour();
		if(hour>=14 || hour<16) {
			return "Good Afternoon";
		}else if(hour>=16  || hour<=19) {
			return "Good Evenning";
		}
		return "Good Night";
	}
}
