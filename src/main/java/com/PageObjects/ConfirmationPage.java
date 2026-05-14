package com.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.Base.BasePage;


public class ConfirmationPage extends BasePage {
	WebDriver driver;

	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver = driver;// initialization
		PageFactory.initElements(driver, this);
	}
	@FindBy(css = ".hero-primary")
	WebElement confirmMsg;

	public void getConfirmationMsg() {
		Assert.assertTrue(confirmMsg.getText().equalsIgnoreCase("Thankyou for the order."));
		isDisplayed(confirmMsg,"Thankyou for the order.");	

		}

}
