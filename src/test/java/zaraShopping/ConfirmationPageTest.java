package zaraShopping;

import org.testng.annotations.Test;

import com.Base.BaseTest;
import com.PageObjects.ConfirmationPage;

public class ConfirmationPageTest extends BaseTest {
	String productName = "ZARA COAT 3";

	@Test
	public void verifyThatUserIsAbleToReceiveOrderConfirmaion() throws InterruptedException {
		loginApplication();
		Thread.sleep(3000);
		dashboardApplication();
		Thread.sleep(3000);
		cartPageApplication();
		Thread.sleep(3000);
		paymentPageApplication();
		Thread.sleep(3000);
		ConfirmationPage confirmationPage = new ConfirmationPage(driver);
		confirmationPage.getConfirmationMsg();
		

	}
}
