package com.PageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage extends LoginPage {
	
	String occupation="Engineer";
	
	@FindBy(xpath = "//input[@id=\"firstName\"]")
	private WebElement input_firstName;
	@FindBy(xpath = "//input[@id=\"lastName\"]")
	private WebElement input_lastName;
	@FindBy(xpath = "//input[@id=\"userEmail\"]")
	private WebElement input_userEmail;
	@FindBy(xpath = "//input[@id=\"userMobile\"]")
	private WebElement input_userMobile;
	@FindBy(xpath = "//select[contains(@class,'custom-select')]")
	private WebElement select_occupation;
	
	
	@FindBy(xpath = "//input[@value='Male']")
	private WebElement input_male;
	@FindBy(xpath = "//input[@value='Female']")
	private WebElement input_female;
	@FindBy(xpath = "//input[@id=\"userPassword\"]")
	private WebElement input_userPassword;
	@FindBy(xpath = "//input[@id=\"confirmPassword\"]")
	private WebElement input_confirmPassword;
	@FindBy(xpath = "//input[@type=\"checkbox\"]")
	private WebElement input_checkbox;
	@FindBy(xpath = "//input[@id=\"login\"]")
	private WebElement btn_RegisterSubmit;
	@FindBy(xpath = "//p//a[@class='text-reset']")
	private WebElement link_Login;
	

	// text
	@FindBy(xpath = "//div//h1[@class='login-title']")
	private WebElement text_Register;
	@FindBy(xpath = "//*[contains(text(),'First Name')]")
	private WebElement label_FirstName;
	@FindBy(xpath = "//*[contains(text(),'Last Name')]")
	private WebElement label_LastName;
	@FindBy(xpath = "//*[contains(text(),'Email')]")
	private WebElement label_Email;
	@FindBy(xpath = "//*[contains(text(),'Phone Number')]")
	private WebElement label_PhoneNumber;
	@FindBy(xpath = "//*[contains(text(),'Occupation')]")
	private WebElement label_Occupation;
	@FindBy(xpath = "//*[contains(text(),'Gender')]")
	private WebElement label_Gender;
	@FindBy(xpath = "//*[contains(text(),'Male')]")
	private WebElement label_Male;
	@FindBy(xpath = "//*[contains(text(),'Female')]")
	private WebElement label_Female;
	@FindBy(xpath = "//*[contains(text(),'Password')]")
	private WebElement label_Password;
	@FindBy(xpath = "//*[contains(text(),'Confirm Password')]")
	private WebElement label_ConfirmPassword;
	@FindBy(xpath = "//*[contains(text(),' I am 18 year or Older ')]")
	private WebElement text_Age;
	@FindBy(xpath = "//input[@value='Register']")
	private WebElement label_Register;
	@FindBy(xpath = "//*[contains(text(),'Already have an account? ')]")
	private WebElement link_LoginText;

	
	public RegistrationPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public void enterFirstName() {
		sendKeys(input_firstName, "Abhinav", "FirstName");
	}

	public void enterlastName() {
		sendKeys(input_lastName, "Pratap", "LastName");
	}

	public void enterEmailId() {
		sendKeys(input_userEmail, "abhinav@gmail.com", "EmaiID");
	}

	public void enterPhoneNumber() {

		sendKeys(input_userMobile, "1234567890", "PhoneNumber");

	}

	public void chooseOccupation() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(select_occupation));
	    Select sel = new Select(dropdown);
	    sel.selectByVisibleText(occupation);
	}
   public void clickOnCheck1Gender() {
		click(input_male, "Male");
	}

	public void enterPassword() {
		sendKeys(input_userPassword, "Abhinav@123", "Password");
	}

	public void enterConfirmPassword() {
		sendKeys(input_confirmPassword, "Abhinav@123", "ConfirmPassword");
	}
	public void clickOnCheckAge() {
		click(input_checkbox, " I am 18 year or Older ");
	}
	
	

	public void clickOnRegisterBtnSubmit() {
		click(btn_RegisterSubmit, "Register Btn");
	}

	public void verifyRegistrationText() {

		isDisplayed(text_Register, "Register");
		isDisplayed(label_FirstName, "First Name");
		isDisplayed(label_LastName, "Last Name");
		isDisplayed(label_Email, "Email Id");
		isDisplayed(label_PhoneNumber, "Phone Number");
		isDisplayed(label_Occupation, "Occupation");
		isDisplayed(label_Gender, "Gender");
		isDisplayed(label_Male, "Male");
		isDisplayed(label_Female, "Female");
		isDisplayed(label_Password, "Password text");
		isDisplayed(label_ConfirmPassword, "Confirm Password text");
		isDisplayed(text_Age, "I am 18 year or Older");
		isDisplayed(label_Register, "Register btn text");
	}

	public void clickOnLoginLink() {
		isDisplayed(link_LoginText, "Already have an account? ");
		//click(link_Login, "Login Linkn");
		
	}

}
