package com.ayush.sbeans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("volvo")
@Primary
public class VolvoBus extends Bus{
	
	@Override
		public void engine() {
				System.out.println("VolvoBus have 1500bhp engine");
		}
		
	@Override
		public void brack() {
			System.out.println("Volvo have powerfull brack.");
		}
}
