package com.fdmgroup.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class FeeCalculatorServiceImplTest {
	
	private static FeeCalculatorServiceImpl fc;
	
	@BeforeAll
	public static void setUp() throws Exception {
		fc = new FeeCalculatorServiceImpl();
	}


	@Test
	void test_CalculateFee_Fee20_UpperBound() {
	
		double inputFee = 100;
		double expectedFee = 20;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is exactly 100, should charge $20 fee");
		
	}
	
	@Test
	void test_CalculateFee_Fee20_LowerBound() {
	
		double inputFee = 0;
		double expectedFee = 20;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is less than 100, should charge $20 fee");

	}
	
	@Test
	void test_CalculateFee_Fee20_WithinBound() {
	
		double inputFee = 50;
		double expectedFee = 20;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is between 0 - 100, correctly charges $20 fee.");

	}
	
	@Test
	void test_CalculateFee_Fee15_UpperBound() {
	
		double inputFee = 500;
		double expectedFee = 15;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is exactly 500, should charge $15 fee");
		
	}
	
	@Test
	void test_CalculateFee_Fee15_LowerBound() {
	
		double inputFee = 101;
		double expectedFee = 15;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is 101, should charge $15 fee");

	}
	
	@Test
	void test_CalculateFee_Fee15_WithinBound() {
	
		double inputFee = 350;
		double expectedFee = 15;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is between 101 - 500, correctly charges $15 fee.");

	}
	
	@Test
	void test_CalculateFee_Fee10_UpperBound() {
	
		double inputFee = 1000;
		double expectedFee = 10;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is exactly 1000, should charge $10 fee");
		
	}
	
	@Test
	void test_CalculateFee_Fee10_LowerBound() {
	
		double inputFee = 501;
		double expectedFee = 10;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is 501, should charge $10 fee");

	}
	
	@Test
	void test_CalculateFee_Fee10_WithinBound() {
	
		double inputFee = 750;
		double expectedFee = 10;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is between 501 - 1000, correctly charges $10 fee.");

	}
	
	@Test
	void test_CalculateFee_Fee5_UpperBound() {
	
		double inputFee = 2000;
		double expectedFee = 5;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is exactly 2000, should charge $5 fee");
		
	}
	
	@Test
	void test_CalculateFee_Fee5_LowerBound() {
	
		double inputFee = 1001;
		double expectedFee = 5;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is 501, should charge $5 fee");

	}
	
	@Test
	void test_CalculateFee_Fee5_WithinBound() {
	
		double inputFee = 1550;
		double expectedFee = 5;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is between 1001 - 2000, correctly charges $5 fee.");

	}
	
	@Test
	void test_CalculateFee_Fee0_UpperBound() {
	
		double inputFee = 3000;
		double expectedFee = 0;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is above 2000, should charge $0 fee");
		
	}
	
	@Test
	void test_CalculateFee_Fee0_LowerBound() {
	
		double inputFee = 2001;
		double expectedFee = 0;
		
		double actualFee = fc.calculateFee(inputFee);
		
		assertEquals(expectedFee, actualFee, "Balance is above 2000, should charge $0 fee");
		
	}
	
	
	
}