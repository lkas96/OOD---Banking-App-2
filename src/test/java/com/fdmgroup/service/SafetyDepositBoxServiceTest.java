package com.fdmgroup.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

public class SafetyDepositBoxServiceTest {
	
	@AfterEach
	public void reset() {
		
		SafetyDepositBoxService service = SafetyDepositBoxService.getInstance();
		
		service.getSafetyDepositBoxes().clear();
		service.setNumberOfSafetyDepositBoxes(0);
		
	}
	

	@Test
	void test_GetInstance_Returns_SameInstace() {
		
		SafetyDepositBoxService service1 = SafetyDepositBoxService.getInstance();
		SafetyDepositBoxService service2 = SafetyDepositBoxService.getInstance();

		assertSame(service1, service2, "Both must point to the same instance object, so confirm singleton pattern.");
	}
	
	@Test
	void test_SetNumberOfSafetyDepositBoxes_Set5_Return5() {
		
		SafetyDepositBoxService service1 = SafetyDepositBoxService.getInstance();
		
		service1.setNumberOfSafetyDepositBoxes(5);
		
		int actualNumberOfSafetyDepositBoxes = service1.getNumberOfSafetyDepositBoxes();
		
		int expectedNumberOfSafetyDepositBoxes = 5;
		
		assertSame(expectedNumberOfSafetyDepositBoxes,actualNumberOfSafetyDepositBoxes, "5 boxes are set, must return 5 boxes.");
	}
	
	@Test
	void test_GetNumberOfSafetyDepositBoxes_Get10_When_10WasSet() {
		
		int expectedNumberOfSafetyDepositBoxes = 10;
		
		SafetyDepositBoxService service1 = SafetyDepositBoxService.getInstance();
		
		service1.setNumberOfSafetyDepositBoxes(10);
		
		int actualNumberOfSafetyDepositBoxes = service1.getNumberOfSafetyDepositBoxes();
		
		assertSame(expectedNumberOfSafetyDepositBoxes,actualNumberOfSafetyDepositBoxes, "Returned 10 boxes,10 boxes were set.");
	}
	
	@Test
	void test_AllocateSafetyDepositBox_Using_Unalloted_Box() {
		
		SafetyDepositBoxService service1 = SafetyDepositBoxService.getInstance();
		service1.setNumberOfSafetyDepositBoxes(5);
		
		List<SafetyDepositBox> currentBoxes = service1.getSafetyDepositBoxes();
		
		SafetyDepositBox sdb1 = service1.allocateSafetyDepositBox();
		SafetyDepositBox sdb2 = service1.allocateSafetyDepositBox();
		SafetyDepositBox sdb3 = service1.allocateSafetyDepositBox();
		sdb1.setAlloted(true);
		sdb2.setAlloted(true);
		sdb3.setAlloted(false);
		
		SafetyDepositBox availBox = service1.allocateSafetyDepositBox();
		
		assertEquals(sdb3, availBox, "Box 3 is not alloted and is available. Successfully allocated Box 3.");
		
	}
	
	@Test
	void test_AllocateSafetyDepositBox_With_No_Unalloted_Box_HavetoCreateNew() {
		
		SafetyDepositBoxService service1 = SafetyDepositBoxService.getInstance();
		service1.setNumberOfSafetyDepositBoxes(3);
		
		SafetyDepositBox sdb1 = service1.allocateSafetyDepositBox();
		SafetyDepositBox sdb2 = service1.allocateSafetyDepositBox();
		
		assertEquals(2, service1.getSafetyDepositBoxes().size(), "Started with 2 boxes.");
		
		SafetyDepositBox newlyCreated = service1.allocateSafetyDepositBox();
		
		assertEquals(3, service1.getSafetyDepositBoxes().size(), "2 boxes allocated, no unalloted one available, created new box. So 3 total now.");
		
	}
	
	@Test
	void test_GetNumberOfAvailableSafetyDepositBoxes_2_OutOf_4_Available() {
		
		SafetyDepositBoxService service1 = SafetyDepositBoxService.getInstance();
		service1.setNumberOfSafetyDepositBoxes(5);
		
		SafetyDepositBox sdb1 = service1.allocateSafetyDepositBox();
		SafetyDepositBox sdb2 = service1.allocateSafetyDepositBox();
		SafetyDepositBox sdb3 = service1.allocateSafetyDepositBox();
		SafetyDepositBox sdb4 = service1.allocateSafetyDepositBox();
		
		sdb3.setAlloted(false);
		sdb4.setAlloted(false);
		
		assertEquals(2, service1.getNumberOfAvailableSafetyDepositBoxes(),"4 boxes total, 2 unavailable, 2 available/unalloted.");
		
	}

}
