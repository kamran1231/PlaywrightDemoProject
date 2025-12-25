package com.qa.opencart.base;

import java.util.Properties;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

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

	@BeforeClass
	public void setup() {

		pf = new PlaywrightFactory();
		prop = pf.init_prop();
		page = pf.initBrowser(prop);
		homepage = new HomePage(page);

	}
	
	@AfterClass
	public void tearDown() {
		page.context().browser().close();
	}

}
