package com.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Base.BasePage;

public class ForgotPage extends BasePage {
	public ForgotPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@placeholder=\"Enter your email address\"]")
	private WebElement input_userEmail;
	@FindBy(xpath = "//input[@id=\"userPassword\"]")
	private WebElement input_userPassword;
	@FindBy(xpath = "//input[@placeholder=\"Confirm Passsword\"]")
	private WebElement input_confirmPassword;
	@FindBy(xpath = "//button[@type=\"submit\"]")
	private WebElement btn_SaveNewPass;
	@FindBy(xpath = "//*[contains(text(),'Login')]")
	private WebElement link_LoginForgot;
	@FindBy(xpath = "//*[contains(text(),'Register')]")
	private WebElement link_RegForgot;

	@FindBy(xpath = "//div//h3[@class=\"card-title text-center\"]")
	private WebElement text_EnterNewPassword;
	@FindBy(xpath = "//*[contains(text(),'Email')]")
	private WebElement label_Email;
	@FindBy(xpath = "//*[contains(text(),'Password')]")
	private WebElement label_Password;
	@FindBy(xpath = "//*[contains(text(),'Confirm Password')]")
	private WebElement label_ConfirmPassword;
	@FindBy(xpath = "//*[contains(text(),'Save New Password')]")
	private WebElement text_SaveNewPass;
	@FindBy(xpath = "//*[contains(text(),'Login')]")
	private WebElement text_LoginForgot;
	@FindBy(xpath = "//*[contains(text(),'Register')]")
	private WebElement text_RegForgot;

	public void enterEmailId() {
		sendKeys(input_userEmail, "abhinav@gmail.com", " EmaiID for Forgot Password");
	}

	public void enterPassword() {
		sendKeys(input_userPassword, "Abhi@123", "New Password ");
	}

	public void enterConfirmPassword() {
		sendKeys(input_confirmPassword, "Abhi@123", "New ConfirmPassword");
	}

	public void clickOnSaveNewPassword() {
		click(btn_SaveNewPass, "Save New Password btn ");
	}

	public void clickOnLoginLink() {
		isDisplayed(text_LoginForgot, "Forgot page Login link ");
		click(link_LoginForgot, "Forget Login Linkn ");
	}

	public void clickOnRegisterLink() {
		isDisplayed(text_RegForgot, "Forgot page Register link");
		click(link_RegForgot, "Forget Register Linkn");
	}
	
	public void verifyForgotPassText() {
			isDisplayed(text_EnterNewPassword, "Enter New Password");
			isDisplayed(label_Email, "Email Id");
			isDisplayed(label_Password, "Password text");
			isDisplayed(label_ConfirmPassword, "Confirm Password text");
			isDisplayed(text_SaveNewPass, "Save New Password");
			isDisplayed(text_LoginForgot, "Forgot page Login link ");
			isDisplayed(text_RegForgot, "Forgot page Register link");


		     }

	}


