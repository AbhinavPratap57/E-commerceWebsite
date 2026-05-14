package com.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Base.BasePage;

public class SignOutPage extends BasePage {
	


	WebDriver driver;

	public SignOutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	@FindBy(css = ".fa-sign-out")
	private WebElement signout;
	
	//SignOut 
		public void clickOnSignOutBtn() {
			click(signout, "Signout Page ");
		}


}
