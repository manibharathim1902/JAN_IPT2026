package com.testng;

import org.testng.Assert;
import org.testng.annotations.Test;


public class softAssertMethod {
	@Test
	private void softAssort()
	{
		String actual = "MavikMani";
		String expected  = "MavikMani";
		Assert.assertEquals(actual, expected);
		System.out.println("VALIDATION DONE");
		
		
	}

}
