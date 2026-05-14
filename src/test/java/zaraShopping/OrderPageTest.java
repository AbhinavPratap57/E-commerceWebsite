package zaraShopping;

import org.testng.annotations.Test;

import com.Base.BaseTest;
import com.PageObjects.OrderPage;

public class OrderPageTest extends BaseTest {
	//String productName = "ZARA COAT 3";

	@Test
	public void verifyThatUserIsAbleToChecktheOrderViewItem() throws InterruptedException {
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
		signOutPageApplication();
		Thread.sleep(2000);
		loginApplication();
		Thread.sleep(2000);
		OrderPage orderPage=new OrderPage(driver);
		Thread.sleep(2000);
		orderPage.clickOnOrderBtn();
		orderPage.clickOnOrderViewBtn();
	}		
		@Test
		public void verifyThatUserIsAbleToChecktheOrderDeleteItem() throws InterruptedException {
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
			signOutPageApplication();
			Thread.sleep(2000);
			loginApplication();
			Thread.sleep(2000);
			OrderPage orderPage=new OrderPage(driver);
			Thread.sleep(2000);
			orderPage.clickOnOrderBtn();
			orderPage.clickOnOrderDeleteBtn();
			Thread.sleep(2000);
	}

}
