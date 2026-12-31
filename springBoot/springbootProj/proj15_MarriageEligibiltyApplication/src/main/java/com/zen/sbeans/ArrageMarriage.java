package com.zen.sbeans;

import org.springframework.stereotype.Component;

@Component("am")
public class ArrageMarriage implements IMarriage {

	@Override
	public boolean ageLimit(int boyAge, int girlAge) {
		return (boyAge>=21 && girlAge>=18);
	}

}
