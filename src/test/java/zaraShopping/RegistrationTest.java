package zaraShopping;

import org.testng.annotations.Test;

import com.Base.BaseTest;
import com.PageObjects.LoginPage;
import com.PageObjects.RegistrationPage;

public class RegistrationTest extends BaseTest {
		@Test
		public void verifyThatUserIsAbleToRegisterTheApplicationThroughRegisterButton() {
			LoginPage loginPage = new LoginPage(driver);
			loginPage.clickOnRegisterButton();
			RegistrationPage registrationPage = new RegistrationPage(driver);
			registrationPage.clickOnRegisterButton();
			registrationPage.verifyRegistrationText();
			registrationPage.enterFirstName();
			registrationPage.enterlastName();
			registrationPage.enterEmailId();
			registrationPage.enterPhoneNumber();
			registrationPage.chooseOccupation();
			registrationPage.clickOnCheck1Gender();
			registrationPage.enterPassword();
			registrationPage.enterConfirmPassword();
			registrationPage.clickOnCheckAge();
			registrationPage.clickOnRegisterBtnSubmit();
			registrationPage.clickOnLoginLink();
		}

		@Test
		public void verifyThatUserIsAbleToRegisterTheApplicationThroughLink() {
			
			LoginPage loginPage = new LoginPage(driver);
			loginPage.clickOnRegisterLink();
			RegistrationPage registrationPage = new RegistrationPage(driver);
			registrationPage.clickOnRegisterButton();
			registrationPage.verifyRegistrationText();
			registrationPage.enterFirstName();
			registrationPage.enterlastName();
			registrationPage.enterEmailId();
			registrationPage.enterPhoneNumber();
			registrationPage.chooseOccupation();
			registrationPage.clickOnCheck1Gender();
			registrationPage.enterPassword();
			registrationPage.enterConfirmPassword();
			registrationPage.clickOnCheckAge();
			registrationPage.clickOnRegisterBtnSubmit();
			registrationPage.clickOnLoginLink();

		}
	}

