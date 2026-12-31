package com.zen.sbean;

import org.springframework.stereotype.Component;

@Component("mrf")
public class MRF_Bat implements Bat{

	@Override
	public String run() {
		return "Cricketer Made Run with MRF Bat";
	}

}
