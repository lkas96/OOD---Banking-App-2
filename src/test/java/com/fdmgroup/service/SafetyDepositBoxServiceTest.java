package com.fdmgroup.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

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
	
	@Test
	void test_ReleaseSafetyDepositBox_Should_Return_False() {
		SafetyDepositBoxService service1 = SafetyDepositBoxService.getInstance();
		service1.setNumberOfSafetyDepositBoxes(1);
		
		SafetyDepositBox sdb1 = service1.allocateSafetyDepositBox();
		service1.releaseSafetyDepositBox(sdb1);
		
		assertEquals(false, sdb1.isAlloted(), "Returns false, successful un-allotment.");
		
	}
	
	@Test
	void test_GetNumberOfAvailableSafetyDepositBoxes_3_out_5() {
		
		SafetyDepositBoxService service1 = SafetyDepositBoxService.getInstance();
		service1.setNumberOfSafetyDepositBoxes(5);
		
		SafetyDepositBox sdb1 = service1.allocateSafetyDepositBox();
		SafetyDepositBox sdb2 = service1.allocateSafetyDepositBox();
		SafetyDepositBox sdb3 = service1.allocateSafetyDepositBox();
		SafetyDepositBox sdb4 = service1.allocateSafetyDepositBox();
		SafetyDepositBox sdb5 = service1.allocateSafetyDepositBox();
		
		sdb1.setAlloted(false);
		sdb3.setAlloted(false);
		sdb5.setAlloted(false);
		
		int actualAvailable = service1.getNumberOfAvailableSafetyDepositBoxes();
		
		assertEquals(3, actualAvailable, "Returns 3 correctly, 3 out of 5 were unalloted.");
		
	}
	
	@Test
	void test_GetReleasedSafetyDepositBox() {
		
		SafetyDepositBoxService service1 = SafetyDepositBoxService.getInstance();
		service1.setNumberOfSafetyDepositBoxes(3);
		
		SafetyDepositBox sdb1 = service1.allocateSafetyDepositBox();
		SafetyDepositBox sdb2 = service1.allocateSafetyDepositBox();
		SafetyDepositBox sdb3 = service1.allocateSafetyDepositBox();
		
		sdb1.setId(111);
		sdb2.setId(222);
		sdb3.setId(333);
		
		service1.releaseSafetyDepositBox(sdb2);
		service1.releaseSafetyDepositBox(sdb3);
		
		Optional<SafetyDepositBox> actual = service1.getReleasedSafetyDepositBox();
		
		assertEquals(sdb2.getId(), actual.get().getId(), "DepositBox 2 and 3 is freed, should return first freed available one with is Box 2.");
		
	}
	
	@Test
	void test_getSafetyDepositBoxes() {
		
		SafetyDepositBoxService service1 = SafetyDepositBoxService.getInstance();
		service1.setNumberOfSafetyDepositBoxes(3);
		
		SafetyDepositBox sdb1 = service1.allocateSafetyDepositBox();
		SafetyDepositBox sdb2 = service1.allocateSafetyDepositBox();
		SafetyDepositBox sdb3 = service1.allocateSafetyDepositBox();
		
		assertEquals(3, service1.getSafetyDepositBoxes().size(), "Expected 3, list size returns 3.");
		
	}
	
	@Test
	void testTwoThreadsNoWaiting() throws InterruptedException {
		SafetyDepositBoxService service1 = SafetyDepositBoxService.getInstance();
		service1.setNumberOfSafetyDepositBoxes(2);
		
		CountDownLatch latch = new CountDownLatch(2);
		AtomicBoolean thread1Waited = new AtomicBoolean(false);
		AtomicBoolean thread2Waited = new AtomicBoolean(false);

		Runnable task = () -> {
			long start = System.currentTimeMillis();
			SafetyDepositBox box = service1.allocateSafetyDepositBox();
			long waited = System.currentTimeMillis() - start;
			if (waited > 100) { // waited longer than 100ms
				if (Thread.currentThread().getName().equals("T1")) thread1Waited.set(true);
				else thread2Waited.set(true);
			}
			try { Thread.sleep(5000); } catch (InterruptedException e) {}
			service1.releaseSafetyDepositBox(box);
			latch.countDown();
		};

		Thread t1 = new Thread(task, "T1");
		Thread t2 = new Thread(task, "T2");

		t1.start();
		t2.start();
		latch.await();

		assertFalse(thread1Waited.get(), "Thread 1 should not have waited.");
		assertFalse(thread2Waited.get(), "Thread 2 should not have waited.");
	}
	
	@Test
	void testThreeThreadsWaiting() throws InterruptedException {
		SafetyDepositBoxService service = SafetyDepositBoxService.getInstance();
		service.setNumberOfSafetyDepositBoxes(2);

		CountDownLatch latch = new CountDownLatch(3);
		AtomicLong t3WaitTime = new AtomicLong(0);

		Runnable task1 = () -> {
			SafetyDepositBox box = service.allocateSafetyDepositBox();
			try { Thread.sleep(5000); } catch (InterruptedException e) {}
			service.releaseSafetyDepositBox(box);
			latch.countDown();
		};

		Runnable task2 = () -> {
			SafetyDepositBox box = service.allocateSafetyDepositBox();
			try { Thread.sleep(5000); } catch (InterruptedException e) {}
			service.releaseSafetyDepositBox(box);
			latch.countDown();
		};

		Runnable task3 = () -> {
			long start = System.currentTimeMillis();
			SafetyDepositBox box = service.allocateSafetyDepositBox();
			long waited = System.currentTimeMillis() - start;
			t3WaitTime.set(waited);
			try { Thread.sleep(2000); } catch (InterruptedException e) {}
			service.releaseSafetyDepositBox(box);
			latch.countDown();
		};

		Thread t1 = new Thread(task1, "T1");
		Thread t2 = new Thread(task2, "T2");
		Thread t3 = new Thread(task3, "T3");

		t1.start();
		t2.start();

		Thread.sleep(200);

		t3.start();
		latch.await();

		assertTrue(t3WaitTime.get() >= 4500, "Thread 3 should have waited at least ~5 seconds before acquiring a box. Actual wait: " + t3WaitTime.get() + " ms");
	}
	
	

}
