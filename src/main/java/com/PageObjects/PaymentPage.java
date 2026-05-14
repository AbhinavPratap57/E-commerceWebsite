package com.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Base.BasePage;

public class PaymentPage extends BasePage {
	


	WebDriver driver;

	public PaymentPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//input[@placeholder='Select Country']")
	private WebElement selectCountryText;

	@FindBy(xpath = "//button[contains(@class,'ta-item')] [2]")
	private WebElement selectIndia;

	@FindBy(css = ".action__submit")
	WebElement submitOrder;
	
	

	public void clickCountry() {
		click(selectCountryText, "Select Country");
	}

	public void selectCountry() {
		Actions a = new Actions(driver);
		a.sendKeys(selectCountryText,"India" ).perform();
		
		click(selectIndia, "India");
	}

	public void clickOnPlaceOrderBtn() {
		click(submitOrder, "Order Place");
	}


}
