package com.fdmgroup.service;

public class FeeCalculatorServiceImpl implements FeeCalculatorService{

	@Override
	public double calculateFee(double amount) {

			if (amount <= 100) {
				return 20; // Assumption - Allows overdraft
			} else if (amount <= 500) {
				return 15;
			} else if (amount <= 1000) {
				return 10;
			} else if (amount <= 2000) {
				return 5;
			} else if (amount > 2000) {
				return 0;
			}
			
		return 20; // Assumption - Full $20 charge for all weird transaction
	}
	
}
