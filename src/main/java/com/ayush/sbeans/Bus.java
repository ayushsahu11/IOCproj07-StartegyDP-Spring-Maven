package com.ayush.sbeans;

import org.springframework.stereotype.Component;

@Component("bus")
public abstract class Bus implements Vehicle{
	@Override
		public void brack() {
				System.out.println("Bus have normal brack");
		}
}
