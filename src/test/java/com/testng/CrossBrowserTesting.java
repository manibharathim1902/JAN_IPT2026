package com.testng;

import org.testng.annotations.Test;

import com.base.Base_Class;

public class CrossBrowserTesting extends Base_Class{
	
	@Test
	private void firefoxBrowser() {
		launchBrowser("firefox");
		lauchUrl("https://www.youtube.com/");
		System.out.println("BROWSER ID : " + Thread.currentThread().getId());
		browserTermination();
		
		
	}
	
	@Test
	private void chromeBrowser() {
		launchBrowser("chrome");
		lauchUrl("https://www.youtube.com/");
		System.out.println("BROWSER ID : " + Thread.currentThread().getId());
		browserTermination();
		
	}
	
	@Test
	private void edgeBrowser() {
		launchBrowser("chrome");
		lauchUrl("https://www.youtube.com/");
		System.out.println("BROWSER ID : " + Thread.currentThread().getId());
		browserTermination();
	
	}

}
