package zaraShopping;

import org.testng.annotations.Test;

import com.Base.BaseTest;
import com.PageObjects.CartPage;
import com.PageObjects.DashboardPage;

public class CartPageTest extends BaseTest {
	String productName = "ZARA COAT 3";

	@Test
	public void verifyThatUserIsAbleToOrderTheItem() throws InterruptedException {
		loginApplication();
		DashboardPage dashboardPage=new DashboardPage(driver);
	    dashboardPage.verifyDashboardPageText();
        Thread.sleep(3000);
	    dashboardPage.clickOnaddProductToCart(productName);// Product add to cart
        Thread.sleep(3000);
	    dashboardPage.clickOnCartButton();
	    Thread.sleep(2000);
	    CartPage cartPage=new CartPage(driver);
	    cartPage.verifyCartPageText();
	    Thread.sleep(3000);
	    cartPage.clickOnCheckoutBtn(); 
	}
	}


