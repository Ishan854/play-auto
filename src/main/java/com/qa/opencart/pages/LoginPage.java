package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	private Page page;
	private  String emailId = "//input[@id='input-email']";
	private String password = "//input[@id='input-password']";
	private String logInBtn = "//input[@value='Login']";
	private String forgetPwdLink = "//div[@class='form-group']//a[normalize-space()='Forgotten Password11']";
	private String logoutLink = "//a[@class='list-group-item'][normalize-space()='Logout']";
	public LoginPage(Page page) {
		this.page = page;
	}
	
	public String getLoginPageTitle() {
		return page.title();
	}
	
	public boolean isForgetPwdLinkIsExist() {
		return page.isVisible(forgetPwdLink);
	}
	
	public boolean doLogin(String appUserName, String appPassword) {
		System.out.println("App Creds" + appUserName + " : " + appPassword);
		page.fill(emailId, appUserName);
		page.fill(password, appPassword);
		page.click(logInBtn);
		if(page.isVisible(logoutLink)) {
			System.out.println("User is Logged in Successfully......");
			return true;
		}
		return false;
	}
	
	
}