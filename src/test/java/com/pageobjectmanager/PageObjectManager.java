package com.pageobjectmanager;

import com.pageobjectmodel.AddressPage;
import com.pageobjectmodel.CheckOutPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.SearchPage;
import com.utility.FileReaderManager;

public class PageObjectManager{
	
	private LoginPage loginPage;
	private FileReaderManager fileReaderManager;
	private static PageObjectManager pageObjectManager;
	private SearchPage searchpage;
	private CheckOutPage checkOutPage;
	private AddressPage addressPage;
	
	
	public LoginPage getLoginPage() {
		if (loginPage == null) {
			loginPage = new LoginPage();			
		}
		return loginPage;
		
	}
	public FileReaderManager getFileReaderManager() {
		if (fileReaderManager == null) {
			fileReaderManager = new FileReaderManager();
		}
		return fileReaderManager;		
	}
public static PageObjectManager getPageObjectManager() {
	if (pageObjectManager == null) {
		pageObjectManager = new PageObjectManager();		
	}
	return pageObjectManager;
}	
//	public static PageObjectManager getPageObjectManager() {
//		if (pageObjectManager == null) {
//			pageObjectManager = new PageObjectManager();
//		}
//		return pageObjectManager;		
//	}
public SearchPage getSearchpage() {
	if (searchpage == null) {
		searchpage = new SearchPage();
	}
	return searchpage;
}
public CheckOutPage getCheckOutPage() {
	if(checkOutPage == null) {
		checkOutPage = new CheckOutPage();
	}
	return checkOutPage;
}
public AddressPage getAddressPage() {
	if(addressPage == null) {
		addressPage = new AddressPage();
	}
	return addressPage;
}


	
	

}
