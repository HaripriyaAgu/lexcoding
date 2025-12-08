package com.infy.lexcoding;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.infy.lexcoding.variable.DicountCalculator;

public class DiscountCalculatorIT {
	
	@Test
	public void testDiscountCalculator() {
		
		DicountCalculator calculator=new DicountCalculator();
		
	double actual=calculator.calculateDscount(200, 20);
		
		assertEquals(160.0,actual );
	}
}
