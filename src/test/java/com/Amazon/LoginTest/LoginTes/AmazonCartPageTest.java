package com.Amazon.LoginTest.LoginTes;

import org.testng.annotations.Test;

import com.Amazon.Pages.AmazonCartPage;
import com.Base.AmazonBaseTest;

public class AmazonCartPageTest extends AmazonBaseTest {

	@Test
	public void verifyThatUserIsAbleToClickFirstItemOrNot() throws InterruptedException {
		SearchApplication();
		Thread.sleep(2000);
		AmazonCartPage amazonCartPage=new AmazonCartPage(driver);
		Thread.sleep(2000);
		amazonCartPage.clickOnFirstItem();
		
	}

	@Test
	public void verifyThatUserIsAbleToClickAddToCardBtn() throws InterruptedException {
		SearchApplication();
		Thread.sleep(2000);
		AmazonCartPage amazonCartPage=new AmazonCartPage(driver);
		Thread.sleep(2000);
		amazonCartPage.clickOnFirstItem();
		Thread.sleep(2000);
		amazonCartPage.clickOnAddToCartBtn();
	}
	@Test
	public void verifyThatUserIsAbleToClickProductAddedInCard() throws InterruptedException {
		SearchApplication();
		Thread.sleep(2000);
		AmazonCartPage amazonCartPage=new AmazonCartPage(driver);
		Thread.sleep(2000);
		amazonCartPage.clickOnFirstItem();
		Thread.sleep(2000);
		amazonCartPage.clickOnAddToCartBtn();
		Thread.sleep(2000);
		amazonCartPage.clickThatItemIsAdded();

		
	}
	
	
	}


