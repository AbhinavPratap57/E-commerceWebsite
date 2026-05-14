package com.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Base.BasePage;

public class DashboardPage extends BasePage {

    WebDriver driver;

    public DashboardPage(WebDriver driver) {
        super(driver);	
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Product Cards
    @FindBy(xpath = "//div[contains(@class,'mb-3')]")
    private List<WebElement> products;

    // Header Buttons
    @FindBy(xpath = "//button[contains(text(),'HOME')]")
    private WebElement homeBtn;

    @FindBy(xpath = "//button[contains(text(),'ORDERS')]")
    private WebElement ordersBtn;

    @FindBy(xpath = "//button[contains(text(),'Cart')]")
    private WebElement cartBtn;

    @FindBy(xpath = "//button[contains(text(),'Sign Out')]")
    private WebElement signOutBtn;
    
    @FindBy(xpath = "//*[@routerlink='/dashboard/cart']")
	private WebElement mainCart;

    public void verifyDashboardPageText() {
        isDisplayed(homeBtn, "Home Button");
        isDisplayed(ordersBtn, "Orders");
        isDisplayed(cartBtn, "Cart Button");
        isDisplayed(signOutBtn, "Sign Out");
    }

    public void clickOnaddProductToCart(String productName) {

        WebElement product = products.stream()
                .filter(p -> p.findElement(By.cssSelector("b"))
                .getText().equals(productName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found: " + productName));
        WebElement addToCartBtn = product.findElement(By.cssSelector("button:last-of-type"));

        click(addToCartBtn, productName + " Add To Cart");
        
    }
        public void clickOnCartButton() {
    		click(mainCart, "My Cart");
    	

    }
}