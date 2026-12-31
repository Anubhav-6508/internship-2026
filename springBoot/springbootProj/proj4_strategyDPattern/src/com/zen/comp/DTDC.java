package com.zen.comp;

import org.springframework.stereotype.Component;

@Component
public final class DTDC implements Courier {

	@Override
	public String deliver(int mesg) {
	
		return mesg+"order items are kept for delivery by DTDC";
	}

}
