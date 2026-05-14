package com.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Base.BasePage;

public class CartPage extends BasePage {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//h1[contains(text(),'My Cart')]")
	private WebElement textMyCart;

	@FindBy(xpath = "//*[@routerlink='/dashboard/cart']")
	private WebElement mainCart;

	@FindBy(xpath = "//*[contains(text(),'ZARA COAT 3')]")
	private WebElement textProductName;

	@FindBy(xpath = "//*[contains(text(),'MRP')]")
	private WebElement textMRP;

	@FindBy(xpath = "//*[contains(text(),'In Stock')]")
	private WebElement textInStock;

	@FindBy(xpath = "//*[contains(text(),'Subtotal')]")
	private WebElement textSubtotal;

	@FindBy(xpath = "//*[contains(text(),'Total')]")
	private WebElement textTotal;

	@FindBy(xpath = "//*[contains(text(),'$')]")
	private WebElement textPrice;
	
	@FindBy(xpath = "//*[contains(text(),'Checkout')]")
	private WebElement checkout;
	
	
	public void verifyCartPageText() {

		isDisplayed(textMyCart, "My Cart Title");
		isDisplayed(textProductName, "Product Name");
		isDisplayed(textMRP, "MRP Text");
		isDisplayed(textInStock, "Stock Status");
		isDisplayed(textSubtotal, "Subtotal Text");
		//isDisplayed(textTotal, "Total Text");
		//isDisplayed(textPrice, "Price Value");
	}
	
	public void clickOnCheckoutBtn() {
		click(checkout, " Checkout Btn");
	}
}