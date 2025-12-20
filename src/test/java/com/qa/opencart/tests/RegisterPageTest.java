package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;

public class RegisterPageTest extends BaseTest {

	
	@Test
	public void registrationPageNavigationTest() {
		registerpage = homepage.navigateToRegisterPage();
		String actualRegistrationTitle = registerpage.getRegistrationPageTitle();
		Assert.assertEquals(actualRegistrationTitle, AppConstants.REGISTRATION_PAGE_TITLE);
	}
	
	@Test
	public void registerTest() {
		registerpage = homepage.navigateToRegisterPage();
		registerpage.doRegisterUser(prop.getProperty("firstname"), prop.getProperty("lastname"),
				prop.getProperty("email"), prop.getProperty("telephone"), prop.getProperty("password"),
				prop.getProperty("confirmPassword"));

	}

}
