package com.Amazon.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Base.BasePage;


public class SearchItemPage extends BasePage {
	
	String value="Electronics";
	 String itemName="iphone 17 pro";
	public SearchItemPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);

	}
	
	@FindBy (css=".nav-search-scope.nav-sprite")
	private WebElement allBtn;
	
	@FindBy (xpath="//input[@placeholder=\"Search Amazon.in\"]")
	private WebElement searchBox;
	
	@FindBy (css="#nav-search-submit-button")
	private WebElement searchButton;
	
	
	
	public void selectItemFromDropdown(String value ) {
		click(allBtn, "All Navigation");
		    WebElement option = driver.findElement(By.xpath("//*[text()='" + value + "']"));
		    option.click();
		    
		    sendKeys(searchBox, itemName,"Search Item");
		    click(searchButton, "searchButton");  
		}
		
	}
	
	
	
	


