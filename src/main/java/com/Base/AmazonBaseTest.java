package com.Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.Amazon.Pages.SearchItemPage;
import com.Amazon.Pages.SignInPage;

public class AmazonBaseTest {
	public WebDriver driver;
	
	String value="Electronics";


	@BeforeMethod
	public void lauchBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
	}

	@AfterMethod
	public void quitBrowser() {
		if (driver != null) {
			// driver.quit();
		}
	}
	public void signInApplication() {

		SignInPage signInPage= new SignInPage(driver);
		signInPage.mouseOverInSignIn();
		signInPage.clickOnMouseSignInBtn();
		signInPage.clickOnEnterNumberOrEmail();
		signInPage.clickOnSingnInContinueBtn();
		signInPage.clickOnEnterSignPassword();
		signInPage.clickOnSingnInBtn();
	}
	public void SearchApplication() {
	SearchItemPage searchItemPage= new SearchItemPage(driver);
	searchItemPage.selectItemFromDropdown(value);
	}
}
