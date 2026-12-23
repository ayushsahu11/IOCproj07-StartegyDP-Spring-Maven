package com.ayush.sbeans;

import org.springframework.stereotype.Component;

@Component("normal")
class NormalBus extends Bus{

	@Override
	public void engine() {
		System.out.println("Normal bus have 500bhp engine");		
	}

}
