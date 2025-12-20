package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;

public class LoginPageTest extends BaseTest {

	@Test
	public void loginPageNavigationTest() {
		loginpage = homepage.navigateToLoginPage();
		String actLoginPageTile = loginpage.getLoginPageTitle();
		System.out.println("login page title: " + actLoginPageTile);
		Assert.assertEquals(actLoginPageTile, AppConstants.LOGIN_PAGE_TITLE);

	}

	public void forgotPwdLinkExistTest() {
		loginpage = homepage.navigateToLoginPage();
		Assert.assertTrue(loginpage.isForgotPwdLink());

	}

}
