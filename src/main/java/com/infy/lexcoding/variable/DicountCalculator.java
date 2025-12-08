package com.infy.lexcoding.variable;

public class DicountCalculator {
// this is for calculator discount	
	// I know
	public double calculateDscount(int totalAmount, int discount) {
		
		return totalAmount*(1-(double) discount/100);
		
	}
	public static void main(String[] args) {
		
		int discount=20;
		int totalAmount=200;
		DicountCalculator calculator =new DicountCalculator();
		
		double result=calculator.calculateDscount(totalAmount, discount);
		System.out.println(result);
	}

}
