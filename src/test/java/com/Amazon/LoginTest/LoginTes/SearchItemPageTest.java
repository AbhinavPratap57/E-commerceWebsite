package com.Amazon.LoginTest.LoginTes;

import org.testng.annotations.Test;

import com.Amazon.Pages.SearchItemPage;
import com.Base.AmazonBaseTest;


public class SearchItemPageTest extends AmazonBaseTest {

	@Test
	public void verifyThatUserIsAbleToSearchItem()
	{
		String value="Electronics";

		//signInApplication();
		SearchItemPage searchItemPage= new SearchItemPage(driver);
		searchItemPage.selectItemFromDropdown(value);
	}
}
