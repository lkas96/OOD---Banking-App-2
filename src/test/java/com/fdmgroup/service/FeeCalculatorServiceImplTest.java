package com.fdmgroup.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FeeCalculatorServiceImplTest {
	
	private static FeeCalculatorServiceImpl fc = new FeeCalculatorServiceImpl();

	@Test
	void test_FeeCalculator_InputLessThanEqualsTo100_5ShouldReturn20_True(Double amount) {
	
		double inputFee = 5;
		double expectedFee = 20;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is less than 100, should charges $20 fee");
		
	}
	
	@Test
	void test_FeeCalculator_InputLessThanEqualsTo100_130ShouldReturn20_False(Double amount) {
	
		double inputFee = 130;
		double expectedFee = 20;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is less than 100, should charges $20 fee");

	}
	
	
	
}