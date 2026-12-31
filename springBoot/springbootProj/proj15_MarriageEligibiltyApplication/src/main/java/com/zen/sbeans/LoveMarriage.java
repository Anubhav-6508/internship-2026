package com.zen.sbeans;

import org.springframework.stereotype.Component;

@Component("lm")
public class LoveMarriage implements IMarriage {

	@Override
	public boolean ageLimit(int boyAge, int girlAge) {
		// TODO Auto-generated method stub
		return (boyAge>15 && girlAge>16);
	}

}
