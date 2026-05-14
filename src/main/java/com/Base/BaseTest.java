package com.Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.PageObjects.CartPage;
import com.PageObjects.ConfirmationPage;
import com.PageObjects.DashboardPage;
import com.PageObjects.LoginPage;
import com.PageObjects.PaymentPage;
import com.PageObjects.SignOutPage;

public class BaseTest {
	public WebDriver driver;
	String productName = "ZARA COAT 3";

	@BeforeMethod
	public void lauchBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}

	@AfterMethod
	public void quitBrowser() {
		if (driver != null) {
			// driver.quit();
		}
	}

	public void loginApplication() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.verifyLoginText();
		loginPage.enterEmailId();
		loginPage.enterPassword();
		loginPage.clickOnLoginBtn();
	}
	public void dashboardApplication() {
		DashboardPage dashboardPage = new DashboardPage(driver);
		dashboardPage.verifyDashboardPageText();
		dashboardPage.clickOnaddProductToCart(productName);// Product add to cart
		dashboardPage.clickOnCartButton();
	}
	public void cartPageApplication() {
	CartPage cartPage = new CartPage(driver);
	cartPage.verifyCartPageText();
	cartPage.clickOnCheckoutBtn();
	}
	public void paymentPageApplication() {
	PaymentPage paymentPage = new PaymentPage(driver);
	paymentPage.clickCountry();
	paymentPage.selectCountry();
	paymentPage.clickOnPlaceOrderBtn();
	}
	public void confirmationPageApplication() {
	ConfirmationPage confirmationPage = new ConfirmationPage(driver);
	confirmationPage.getConfirmationMsg();
	}
	public void signOutPageApplication() {
	SignOutPage signOutPage=new SignOutPage(driver);
	signOutPage.clickOnSignOutBtn();
	}
	
}
