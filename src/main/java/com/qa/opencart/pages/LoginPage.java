package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	
	private Page page;
	
	//String Locators
	private String emailId = "//input[@id='input-email']";
	private String password = "//input[@id='input-password']";
	private String forgotPwdLink = "//div[@class='form-group']//a[normalize-space()='Forgotten Password']";
	private String loginBtn = "//input[@value='Login']";
	private String logoutLink = "//a[@class='list-group-item'][normalize-space()='Logout']";
	
	//2. Constructor
	public LoginPage(Page page) {
		this.page=page;
	}
	
	//3. Page actions/methods
	
	public String getLoginPageTitle() {
		String loginPageTitle = page.title();
		return loginPageTitle;
	}
	
	public boolean isForgotPwdLink() {
		return page.isVisible(forgotPwdLink);
	}
	
	public boolean doLogin(String appUserEmail, String appPassword) {
		
		System.out.println("App cred: "+ appUserEmail + ": "+ appPassword);
		page.fill(emailId, appUserEmail);
		page.fill(password, appPassword);
		page.click(loginBtn);
		if(page.isVisible(logoutLink)) {
			System.out.println("User is logged in successfully!");
			return true;
		}
		return false;
		
		
	}
	

}
