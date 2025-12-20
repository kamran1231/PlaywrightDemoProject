package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class HomePage {
	
	private Page page;
	
	//String locators
	private String search = "input[name='search']";
	private String searchIcon = "div#search button";
	private String searchPageHeader = "div#content h1";
	private String loginLink = "(//a[text()='Login'])[1]";
	private String registerLink = "(//a[text()='Register'])[1]";
	private String accountLink = "//span[normalize-space()='My Account']";
	
	
	// Page constructor
	public HomePage(Page page) {
		this.page=page;
	}
	
	//Page actions and methods:
	public String getPageTitle() {
		String title =page.title();
		System.out.println("Page title: "+ title);
		return title;
	}
	
	
	public String getHomePageURL() {
		String url =page.url();
		System.out.println("Page url: "+ url);
		return url;
	}
	
	public RegisterPage navigateToRegisterPage() {
		page.click(accountLink);
		page.click(registerLink);
		return new RegisterPage(page);
	}
	
	
	public LoginPage navigateToLoginPage() {
		page.click(accountLink);
		page.click(loginLink);
		return new LoginPage(page);
		
	}
	
	
	
	public String doSearch(String productName) {
		page.fill(search, productName);
		page.click(searchIcon);
		String header =page.textContent(searchPageHeader);
		System.out.println("Search header: "+ header);
		return header;
	}
	
	

}
