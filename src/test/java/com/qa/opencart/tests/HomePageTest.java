package com.qa.opencart.tests;

import org.testng.AssertJUnit;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;

public class HomePageTest extends BaseTest{

	

	@Test
	public void homePageTitleTest() {
		String actualTitle = homepage.getPageTitle();
		AssertJUnit.assertEquals(actualTitle, AppConstants.HOME_PAGE_TITLE);
	}

	@Test
	public void homePageURLTest() {
		String actualURL = homepage.getHomePageURL();
		AssertJUnit.assertEquals(actualURL, prop.getProperty("url"));
	}

	@DataProvider(name = "searchData")
	public Object[][] getProductData() {
		return new Object[][] { 
			{ "Macbook", "Search - Macbook" }, 
			{ "iPhone", "Search - iPhone" },
			{ "Samsung", "Search - Samsung" } 
			};
	}
	
	@Test(dataProvider = "searchData")
	public void searchTest(String productName,String expectedHeader) {
		String actualHeader = homepage.doSearch(productName);
		AssertJUnit.assertEquals(actualHeader, expectedHeader);

	}

//	@Test(dataProvider = "searchData")
//	public void searchTest() {
//		String actualHeader = homepage.doSearch("Macbook");
//		Assert.assertEquals(actualHeader, "Search - Macbook");
//
//	}

	

}
