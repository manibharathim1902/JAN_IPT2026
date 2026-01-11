package com.runner;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;
import com.utility.ReadExcelData;

public class TestRunner extends Base_Class {	
 public static void main(String[] args) throws AWTException, InterruptedException {
	 launchBrowser(PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("browser"));
	 lauchUrl(PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("url"));
	 PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
	 PageObjectManager.getPageObjectManager().getSearchpage().searchProduct();
	 PageObjectManager.getPageObjectManager().getCheckOutPage().checkoutProduct();
	PageObjectManager.getPageObjectManager().getAddressPage().placeOrder();
	 
	 
	 
       }
		
	}


