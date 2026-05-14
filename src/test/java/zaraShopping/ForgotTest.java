package zaraShopping;

import org.testng.annotations.Test;

import com.Base.BaseTest;
import com.PageObjects.ForgotPage;
import com.PageObjects.LoginPage;

public class ForgotTest extends BaseTest {

	@Test
	public void verifyThatUserIsAbleToForgotPasswordTheApplicationThroughForgotLink() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.clickOnForgotLink();
		ForgotPage forgotPage = new ForgotPage(driver);
		forgotPage.verifyForgotPassText();
		forgotPage.enterEmailId();
		forgotPage.enterPassword();
		forgotPage.enterConfirmPassword();
		forgotPage.clickOnSaveNewPassword();
		forgotPage.clickOnLoginLink();
	}

	@Test
	public void verifyThatUserIsAbleToForgotPasswordTheApplicationThroughForgotLinkAfterRegistration() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.clickOnForgotLink();
		ForgotPage forgotPage = new ForgotPage(driver);
		forgotPage.verifyForgotPassText();
		forgotPage.enterEmailId();
		forgotPage.enterPassword();
		forgotPage.enterConfirmPassword();
		forgotPage.clickOnSaveNewPassword();
		forgotPage.clickOnRegisterLink();

	}
}
