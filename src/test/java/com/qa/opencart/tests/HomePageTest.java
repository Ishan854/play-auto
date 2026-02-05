package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constant.AppConstant;

public class HomePageTest extends BaseTest {

	@Test(priority = 1)
	public void homePageTitleTest() {
		String actualTitle = homePage.getHomePageTitle();
		Assert.assertEquals(actualTitle, AppConstant.HOME_PAGE_TITLE);
	}

	@Test(priority = 2)
	public void homePageUrlTest() {
		String actualUrl = homePage.getHomePageUrl();
		Assert.assertEquals(actualUrl, prop.getProperty("url"));
	}
 
	@Test(priority = 3, dataProvider = "getProductData")
	public void searchTest(String productName) {
		String actualSearch = homePage.doSearch(productName);
		Assert.assertEquals(actualSearch, "Search - " + productName);
	}

	@DataProvider
	public Object[][] getProductData() {
		return new Object[][] { { "MacBook" }, { "iMac" }, { "Samsung" } };
	}
}