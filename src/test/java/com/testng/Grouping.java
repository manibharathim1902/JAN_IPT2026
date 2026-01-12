package com.testng;

import org.testng.annotations.Test;

public class Grouping {
	
	@Test(groups = "BIKE")
	private void yamaha()
	{
		System.out.println("YAMAHA");
	}
	@Test(groups = "BIKE")
	private void suzuki()
	{
		System.out.println("SUZUKI");
	}
	@Test(groups = "BIKE")
	private void pulsar()
	{
		System.out.println("PULSAR");
	}
	@Test(groups = "CAR")
	private void contasa()
	{
		System.out.println("CONTASA");
	}
	@Test(groups = "CAR")
	private void audi()
	{
		System.out.println("AUDI");
	}
	@Test(groups = "CAR")
	private void porche()
	{
		System.out.println("PORCHE");
	}
	@Test(groups = "EC")
	private void smartTv()
	{
		System.out.println("SMARTTV");
	}
	@Test(groups = "EC")
	private void watch()
	{
		System.out.println("WACTH");
	}
	@Test(groups = "EC")
	private void mobile()
	{
		System.out.println("MOBILE");
	}


}
