package zaraShopping;

import org.testng.annotations.Test;

import com.Base.BaseTest;
import com.PageObjects.SignOutPage;

public class SignOutPageTest extends BaseTest {
	//String productName = "ZARA COAT 3";

	@Test
	public void verifyThatUserIsAbleToSignOutOrNot() throws InterruptedException {
		loginApplication();
		Thread.sleep(3000);
		dashboardApplication();
		Thread.sleep(3000);
		cartPageApplication();
		Thread.sleep(3000);
		paymentPageApplication();
		Thread.sleep(3000);
		confirmationPageApplication();
		Thread.sleep(3000);
		SignOutPage signOutPage=new SignOutPage(driver);
		Thread.sleep(3000);
		signOutPage.clickOnSignOutBtn();

	}

}
