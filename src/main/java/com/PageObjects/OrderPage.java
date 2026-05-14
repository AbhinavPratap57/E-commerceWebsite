package com.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Base.BasePage;

public class OrderPage extends BasePage {
	


	WebDriver driver;

	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	@FindBy(xpath = "//*[@routerlink='/dashboard/myorders']")
	private WebElement mainOrder;
	
	@FindBy(xpath = "(//*[contains(text(),'View')])[2]")
	private WebElement orderView;

	@FindBy(xpath = "(//*[contains(text(),'Delete')])[1]")
	private WebElement orderDelete;
		
	//Order Check
		public void clickOnOrderBtn() {
			click(mainOrder, "Order Page ");
		}
	//click on view
			public void clickOnOrderViewBtn() {
				click(orderView, "Order is View ");	
		}
		
	//click on delete
			public void clickOnOrderDeleteBtn() {
				click(orderDelete, "Order is Delete ");	
		}	


}
