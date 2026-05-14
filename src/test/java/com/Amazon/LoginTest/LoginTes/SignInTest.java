package com.Amazon.LoginTest.LoginTes;

import org.testng.annotations.Test;

import com.Amazon.Pages.SignInPage;
import com.Base.AmazonBaseTest;


public class SignInTest extends AmazonBaseTest {

	@Test
	public void verifyThatUserIsAbleToClickTheSignInBtn()
	{
		SignInPage signInPage= new SignInPage(driver);
		signInPage.mouseOverInSignIn();
		signInPage.clickOnMouseSignInBtn();
		signInPage.clickOnEnterNumberOrEmail();
		signInPage.clickOnSingnInContinueBtn();
		signInPage.clickOnEnterSignPassword();
		signInPage.clickOnSingnInBtn();
	}
}
