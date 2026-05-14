package com.Amazon.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Base.BasePage;

public class AmazonCartPage extends BasePage {

	WebDriver driver;

	public AmazonCartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath= "(//*[@class='a-size-base-plus a-spacing-none a-color-base a-text-normal'])[1]")
	private WebElement firstItem;

	@FindBy(xpath = "(//*[@id='add-to-cart-button'])[2]")
	private WebElement addToCart;

	@FindBy(id = "nav-cart-count")
	private WebElement goToCart;
	
	
    public void clickOnFirstItem() {
    	
    	scrollDown(600);
		click(firstItem, "My first Item");
		 // Switch to new tab
	    for(String windowHandle : driver.getWindowHandles()) {
	        driver.switchTo().window(windowHandle);
	    }
		
    }
	
    public void clickOnAddToCartBtn() {

        scrollToElement(addToCart, "Add To Cart Button");
        click(addToCart, "Add To Cart Button");
    }
    
    public void clickThatItemIsAdded() {
        click(goToCart, "Add To Cart Button");

       
    } 
}