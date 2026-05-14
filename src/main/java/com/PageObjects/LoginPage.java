package com.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Base.BasePage;

public class LoginPage extends BasePage {

		@FindBy(xpath = "//input[@id=\"userEmail\"]")
		private WebElement input_Email;

		@FindBy(xpath = "//input[@id=\"userPassword\"]")
		private WebElement input_Password;

		@FindBy(xpath = "//input[@id=\"login\"]")
		private WebElement btn_Login;

		@FindBy(xpath = "//*[contains(text(),'Email')]")
		private WebElement text_Email;

		@FindBy(xpath = "//*[contains(text(),'Password')]")
		private WebElement text_Password;

		@FindBy(xpath = "//*[contains(text(),'Log in')]")
		private WebElement label_LogIn;

		@FindBy(xpath = "//*[@class=\"btn1\"]")
		private WebElement btn_Register;

		@FindBy(xpath = "//*[contains(text(),'have')]")
		private WebElement link_Registration;

		@FindBy(xpath = "//*[contains(text(),'Forgot')]")
		private WebElement link_Forgot_Pswd;

		public LoginPage(WebDriver driver) {
			super(driver);
			PageFactory.initElements(driver, this);

		}

		public void enterEmailId() {

			sendKeys(input_Email, "abhinav12345@gmail.com", "EmaiID");

		}

		public void enterPassword() {

			sendKeys(input_Password, "Abhinav@1234", "Password");

		}

		public void clickOnLoginBtn() {

			click(btn_Login, "Login Btn");

		}

		public void verifyLoginText() {
			isDisplayed(label_LogIn, "Log in");
			isDisplayed(text_Email, "Email text");
			isDisplayed(text_Password, "Password text");
		}

		public void clickOnRegisterButton() {
			click(btn_Register, "Register button");
		}

		public void clickOnRegisterLink() {
			
			isDisplayed(link_Registration, "Registartion Link");
			click(link_Registration, "Register Linkn");
		}

		public void clickOnForgotLink() {
			click(link_Forgot_Pswd, "Forgot password link");
		}

	}


