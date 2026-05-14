package zaraShopping;

import org.testng.annotations.Test;

import com.Base.BaseTest;
import com.PageObjects.LoginPage;

public class LoginTest extends BaseTest {
		
		@Test
		public void verifyThatUserIsAbleToLoginTheApplication()
		{
			LoginPage loginPage= new LoginPage(driver);
			loginPage.verifyLoginText();
			loginPage.enterEmailId();
			loginPage.enterPassword();
			loginPage.clickOnLoginBtn();	
			loginPage.clickOnRegisterButton();
			
		}

	}


