package com.fdmgroup.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SafetyDepositBoxService {

	private static SafetyDepositBoxService safetyDepositBoxService;
	private List<SafetyDepositBox> safeDepositBoxes = new ArrayList<>();
	private static int numberOfSafetyDepositBox;

	private static boolean instanceCreated = false;

	private volatile boolean isWaitingForFreeBox = false;

	private SafetyDepositBoxService() {
		// Prevents instances created externally
	}

	public synchronized static SafetyDepositBoxService getInstance() {
		if (instanceCreated != true) {
			safetyDepositBoxService = new SafetyDepositBoxService();
			instanceCreated = true;
			return safetyDepositBoxService;
		}
		return safetyDepositBoxService;
	};

	public void setNumberOfSafetyDepositBoxes(int numberOfSafetyDepositBoxes) {
		SafetyDepositBoxService.numberOfSafetyDepositBox = numberOfSafetyDepositBoxes;
	}

	public int getNumberOfSafetyDepositBoxes() {
		return SafetyDepositBoxService.numberOfSafetyDepositBox;
	}

	public synchronized SafetyDepositBox allocateSafetyDepositBox() {

		boolean isContinuous = true; // Required for Tier 2b Check

		while (isContinuous) {

			// Tier 1 Check: Use available non-alloted box
			Optional<SafetyDepositBox> avail = getReleasedSafetyDepositBox();
			if (avail.isPresent()) {
				avail.get().setAlloted(true);
				return avail.get();
			}

			// Tier 2a Check: Check max limit and create new
			if (safeDepositBoxes.size() < numberOfSafetyDepositBox) {

				SafetyDepositBox newSdb = new SmallSafetyDepositBox();
				safeDepositBoxes.add(newSdb);
				newSdb.setAlloted(true);
				return newSdb;

			}

			// Tier 2b Check: Max limited reached, waiting for boxes to be non-alloted,
			// constantly checking/running
			try {

				isWaitingForFreeBox = true;
				this.wait();

			} catch (InterruptedException e) {

				isWaitingForFreeBox = false;
				Thread.currentThread().interrupt();
				return null;
			}

		}
		return null;
	}

	public synchronized void releaseSafetyDepositBox(SafetyDepositBox sdb) {
		boolean allotmentStatus = sdb.isAlloted();

		if (allotmentStatus == true) {
			sdb.setAlloted(false);
			this.notifyAll();

		} else {
			System.out.println("This safety deposit box is already unalloted.");
		}

	}

	public synchronized int getNumberOfAvailableSafetyDepositBoxes() {
		int counter = 0;
		
		for (SafetyDepositBox s : safeDepositBoxes) {
			if (!s.isAlloted()) {
				counter++;
			}
		}
		
		return counter;
		
	}

	public synchronized Optional<SafetyDepositBox> getReleasedSafetyDepositBox() {

		// Goes through the list and returns the first non-alloted box
		for (SafetyDepositBox s : safeDepositBoxes) {
			if (!s.isAlloted()) {
				return Optional.of(s);
			}
		}
		return Optional.empty();

	}

	public synchronized List<SafetyDepositBox> getSafetyDepositBoxes() {
		return this.safeDepositBoxes;
	}

}
