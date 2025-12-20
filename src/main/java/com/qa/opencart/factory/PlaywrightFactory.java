package com.qa.opencart.factory;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {

	Playwright playwright;
	Browser browser;
	BrowserContext context;
	Page page;
	Properties prop;

	public Page initBrowser(Properties prop) {
		
		String browserName = prop.getProperty("browser").trim();

		System.out.println("browser name is: " + browserName);

		playwright = Playwright.create();

		switch (browserName.toLowerCase()) {
		case "chrome":
			browser = playwright.chromium()
					.launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));
			break;

		case "chromium":
			browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			break;
		case "firefox":
			browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
			break;

		case "safari":
			browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
			break;

		default:
			browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		}

		context = browser.newContext();
		page = context.newPage();
		page.navigate(prop.getProperty("url").trim());

		return page;

	}
	
	/**
	 * This method is used to initialize the properties from config file
	 * @return 
	 */
	
	public Properties init_prop() {
		
		try {
			FileInputStream file = new FileInputStream("./src/test/resource/config/config.properties");
			prop = new Properties();
			prop.load(file);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return prop;
		
	}

}
