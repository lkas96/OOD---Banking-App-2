package com.fdmgroup.service;

public abstract class SafetyDepositBox {
	
	private boolean isAlloted;
	private double id;
	
	public boolean isAlloted() {
		return this.isAlloted;
	}
	
	public void setAlloted(boolean status) {
		this.isAlloted = status;
	}
	
	public double getId() {
		return this.id;
	}
	
	public void setId(double id) {
		this.id = id;
	}

}
