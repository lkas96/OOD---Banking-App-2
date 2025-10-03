package com.fdmgroup.service;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class AccountServiceImplTest {
	
	@Mock
	private AccountReaderDAO mockAccountReaderDAO;
	
	@Mock
	private AccountWriterDAO mockAccountWriterDAO;
	
	@InjectMocks
	private AccountServiceImpl accountService;
	
	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}
	
	@Test
	void test_AccountService_GetAccounts_Returns_List_ReaderDAO() {
		
		List<Account> expectedAccounts = new ArrayList<>();
		
		Account dummyOne = mock(Account.class);
		Account dummyTwo = mock(Account.class);
		Account dummyThree = mock(Account.class);
		
		expectedAccounts.add(dummyOne);
		expectedAccounts.add(dummyTwo);
		expectedAccounts.add(dummyThree);
		
		when(mockAccountReaderDAO.readAccounts()).thenReturn(expectedAccounts);
		
		List<Account> returnedAccounts = accountService.getAccounts();
		
		assertEquals(expectedAccounts, returnedAccounts, "AccountService should return list of all accounts by DAO reader.");
		
		verify(mockAccountReaderDAO).readAccounts();
	}
	
	@Test
	void test_AccountService_RemoveAccount_Deletes_Account_WriterDAO() {
		
		Account dummyAccount = mock(Account.class);
		
		accountService.removeAccount(dummyAccount);
		
		verify(mockAccountWriterDAO,times(1)).deleteAccount(dummyAccount);

	}
	
	@Test
	void test_AccountService_CreateAccount_Creates_Account_WriterDAO() {
		
		Account dummyAccount = mock(Account.class);

		accountService.createAccount(dummyAccount);
		
		verify(mockAccountWriterDAO, times(1)).createAccount(dummyAccount);
	
	}

}
