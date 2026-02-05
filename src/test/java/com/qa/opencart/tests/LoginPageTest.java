package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constant.AppConstant;

public class LoginPageTest extends BaseTest {
	@Test(priority = 1)
	public void loginPageNavigationTest() {
		loginPage = homePage.navigateToLoginPage();
		String actualLoginPageTitle = loginPage.getLoginPageTitle();
		System.out.println("Login Page Title" + actualLoginPageTitle);
		Assert.assertEquals(actualLoginPageTitle, AppConstant.LOGIN_PAGE_TITLE);
	}

	@Test(priority = 2)
	public void forgetPwdLinkExistTest() {
		Assert.assertTrue(loginPage.isForgetPwdLinkIsExist());
	}
	
	@Test(priority = 3)
	public void appLoinTest() {
		Assert.assertTrue(loginPage.doLogin(prop.getProperty("username").trim(), prop.getProperty("password").trim()));
	}
	
}
