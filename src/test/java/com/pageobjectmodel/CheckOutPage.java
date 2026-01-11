package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelement.CheckOutPageInterfaceElements;

public class CheckOutPage extends Base_Class implements CheckOutPageInterfaceElements{
	@FindBy(id = cart_id)
	private WebElement cart;
	
	@FindBy(xpath = placeOrder_xpath)
	private WebElement placeOrder;
	
	public CheckOutPage() {
		PageFactory.initElements(driver, this);
	}
	
	
	public void checkoutProduct() {
		implicitWait(30);
		clickOnElement(cart);
		implicitWait(10);
		takeScreenshot("C:\\selenium\\Maven_Project\\Screenshots.png");
		clickOnElement(placeOrder);
	
		
		
	}

}



