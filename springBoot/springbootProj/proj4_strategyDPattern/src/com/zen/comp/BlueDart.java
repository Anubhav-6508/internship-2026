package com.zen.comp;

import org.springframework.stereotype.Component;

@Component
public final class BlueDart implements Courier {

	@Override
	public String deliver(int mesg) {
		// TODO Auto-generated method stub
		return mesg+" order items are kept for delivery by BlueDart";
	}

}
