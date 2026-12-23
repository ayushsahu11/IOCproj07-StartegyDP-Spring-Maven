package com.ayush.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("driver")
public class Driver {
		@Autowired
		@Qualifier("normal")
		private Vehicle vehicle;
		
		public void drive() {
			vehicle.brack();
			vehicle.engine();
		}
}
