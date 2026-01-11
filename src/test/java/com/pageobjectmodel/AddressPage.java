package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelement.AddressPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class AddressPage extends Base_Class implements AddressPageInterfaceElements{
	
	@FindBy(id = name_id)
	private WebElement name;
	
	@FindBy(id = country_id)
	private WebElement country;
	
	@FindBy(id = city_id)
	private WebElement city;
	
	@FindBy(id = creditCard_id)
	private WebElement card;
	
	@FindBy (id = month_id)
	private WebElement month;
	
	@FindBy (id = year_id)
	private WebElement year;
	
	@FindBy(xpath = purchase_xpath)
	private WebElement purchase;
	
	@FindBy (xpath = ok_xpath)
	private WebElement ok;
	
	@FindBy(xpath = box_xpath)
	private WebElement leadtext;
	
	@FindBy(xpath = message_xpath)
	private WebElement Thankyou;
	
	@FindBy(xpath = logout_xpath)
	private WebElement logout;
	
	public AddressPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void placeOrder() {
		
		//name
		clickOnElement(name);
		passInput(name, "mavikmani");
		
		//country
		clickOnElement(country);
		passInput(country, "india");
		
		//city
		clickOnElement(city);
		passInput(city, "chennai");
		
		//month
		clickOnElement(month);
		passInput(month, "june");
		
		//year
		clickOnElement(year);
		passInput(year, "2026");
		
		//card
		clickOnElement(card);
		passInput(card, "1234567891011123");
		
		clickOnElement(purchase);
		implicitWait(10);
		
		getText(Thankyou);
		getText(leadtext);
		
		takeScreenshot("C:\\selenium\\Maven_Project\\Screenshots.png");
		
		clickOnElement(ok);
		
	}

}
