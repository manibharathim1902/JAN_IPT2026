package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelement.SearchPageInterfaceElements;

public class SearchPage extends Base_Class implements SearchPageInterfaceElements{
	
	@FindBy(linkText = laptop_linktext)
	private WebElement Laptops;
	
	@FindBy(xpath = model_xpath)
	private WebElement Sony;
	
	@FindBy(xpath = addtocart_xpath)
	private WebElement cart;
	
	
	public SearchPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void searchProduct() {
		implicitWait(10);
		setExplicitWait(Laptops,10);
		clickOnElement(Laptops);
		setExplicitWait(Sony,10);
		clickOnElement(Sony);
		setExplicitWait(cart, 10);
		clickOnElement(cart);
		getAlertText();
		handleAlert("accept");
		
	}
	

}
