package com.Amazon.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Base.BasePage;

public class SignInPage extends BasePage {

	@FindBy(id = "nav-link-accountList-nav-line-1")
	private WebElement accountSignIn;
	
	@FindBy(css = ".nav-action-inner")
	private WebElement mouseSignInBtn;

	@FindBy(id = "ap_email_login")
	private WebElement enterMobileOrEmail;
	
	@FindBy(css = ".a-button-input")
	private WebElement continueBtn;
	

	@FindBy(id = "ap_password")
	private WebElement enterSignInPass;
	

	@FindBy(css = "#auth-signin-button")
	private WebElement signInBtn;
	
	

	public SignInPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);

	}

	public void mouseOverInSignIn() {
		Actions act = new Actions(driver);
		waitForVisibility(accountSignIn, "Wait until sign in buttton show");
		act.moveToElement(accountSignIn).perform();

	}
	public void clickOnMouseSignInBtn() {
		click(mouseSignInBtn, "Sign In Btn");
	}
	
	public void clickOnEnterNumberOrEmail() {
		sendKeys(enterMobileOrEmail, "8268276561","Mobile Number");
	}
	
	public void clickOnSingnInContinueBtn() {
		click(continueBtn, "Continue Sign In");
	}
	
	public void clickOnEnterSignPassword() {
		sendKeys(enterSignInPass, "Abhinav@123","Password");
	}
	public void clickOnSingnInBtn() {
		click(signInBtn, "Sign In button");
	}
	
}
