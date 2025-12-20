package com.qa.opencart.pages;


import com.microsoft.playwright.Page;

public class RegisterPage {
	
	private Page page;
	
	//String locators
	private String firstname = "input#input-firstname";
	private String lastname = "input#input-lastname";
	private String emailId = "//input[@id='input-email']";
	private String telephone = "input#input-telephone";
	private String password = "input#input-password";
	private String cnfrmPassword = "input#input-confirm";
	private String checkBox = "//input[@name='agree']";
	private String continueButton = "//input[@value='Continue']";
	
	
	//Page constructor
	public RegisterPage(Page page) {
		
		this.page=page;
	}
	
	//Page actions and methods
	public String getRegistrationPageTitle() {
		String registrationTitle = page.title();
		return registrationTitle;
	}
	

	public void doRegisterUser(String fname,String lname,String eml,String tphone,String psw,String conPsw) {
		page.fill(firstname,fname);
		page.fill(lastname, lname);
		page.fill(emailId, eml);
		page.fill(telephone, tphone);
		page.fill(password, psw);
		page.fill(cnfrmPassword, conPsw);
		page.click(checkBox);
		//page.click(continueButton);
		
		
	}

	

}
