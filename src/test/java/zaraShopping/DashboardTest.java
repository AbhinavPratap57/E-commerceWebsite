package zaraShopping;

import org.testng.annotations.Test;

import com.Base.BaseTest;
import com.PageObjects.DashboardPage;

public class DashboardTest extends BaseTest {
	String productName = "ZARA COAT 3";

	@Test
	public void verifyThatUserIsAbleToAddItemInCart() throws InterruptedException {
		loginApplication();
		DashboardPage dashboardPage = new DashboardPage(driver);
		dashboardPage.verifyDashboardPageText();
		Thread.sleep(3000);
	}

	@Test

	public void verifyThatUserAbleToCheckProductCartPageOrNot() throws InterruptedException {
		loginApplication();
		DashboardPage dashboardPage = new DashboardPage(driver);
		dashboardPage.verifyDashboardPageText();
		Thread.sleep(3000);
		dashboardPage.scrollDown(300);
		dashboardPage.clickOnaddProductToCart(productName);// Product add to cart
		dashboardPage.scrollToTop();
		Thread.sleep(3000);
		dashboardPage.clickOnCartButton();
	}
}
