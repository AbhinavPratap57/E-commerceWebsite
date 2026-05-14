package zaraShopping;

import org.testng.annotations.Test;

import com.Base.BaseTest;
import com.PageObjects.PaymentPage;

public class PaymentPageTest extends BaseTest {
	String productName = "ZARA COAT 3";

	@Test
	public void verifyThatUserIsAbleToOrderTheItem() throws InterruptedException {
		loginApplication();
		Thread.sleep(2000);
		dashboardApplication();
		Thread.sleep(2000);
		cartPageApplication();
		Thread.sleep(2000);
		PaymentPage paymentPage = new PaymentPage(driver);
		paymentPage.clickCountry();
		Thread.sleep(1000);
		paymentPage.selectCountry();
		Thread.sleep(2000);
		paymentPage.clickOnPlaceOrderBtn();
		Thread.sleep(2000);

	}
}
