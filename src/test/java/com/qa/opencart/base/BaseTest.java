package com.qa.opencart.base;

import java.util.Properties;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.microsoft.playwright.Page;
import com.qa.opencart.factory.PlaywrightFactory;
import com.qa.opencart.pages.HomePage;
import com.qa.opencart.pages.LoginPage;
import com.qa.opencart.pages.RegisterPage;

public class BaseTest {
	
	PlaywrightFactory pf;
	Page page;
	protected HomePage homepage;
	protected Properties prop;
	protected RegisterPage registerpage;
	protected LoginPage loginpage;

	@BeforeTest
	public void setup() {

		pf = new PlaywrightFactory();
		prop = pf.init_prop();
		page = pf.initBrowser(prop);
		homepage = new HomePage(page);

	}
	
	@AfterTest
	public void tearDown() {
		page.context().browser().close();
	}

}
