package com.testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SimpleAnnotations {
	
	@BeforeSuite
	private void propertySetting() {
		System.out.println("PROPERTY SETTING");
	}
	@BeforeTest
	private void browserLaunch() {
		System.out.println("BROWSER LAUNCH");
	}
	@BeforeClass
	private void urlLaunch() {
		System.out.println("URL LAUNCH");
	}
	@BeforeMethod
	private void login() {
		System.out.println("LOGIN");
	}
	@Test
	private void men() {
		System.out.println("Men");
	}
	@Test
	private void women() {
		System.out.println("Women");
	}
	@Test
	private void kids() {
		System.out.println("Kids");
	}
	@AfterMethod
	private void logout() {
		System.out.println("LOGOUT");
	}
	@AfterClass
	private void screenshot() {
		System.out.println("SCREEN SHOT");
	}
	@AfterClass
	private void browserClose() {
		System.out.println("BROWSER Close");
	}@AfterSuite
	private void terminationBrowser() {
		System.out.println("TERMINATE BROWSER");
	}

}
