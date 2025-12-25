package com.qa.opencart.factory;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;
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

	private static ThreadLocal<Browser> tlBrowser = new ThreadLocal<Browser>();
	private static ThreadLocal<BrowserContext> tlBrowserContext = new ThreadLocal<BrowserContext>();
	private static ThreadLocal<Page> tlPage = new ThreadLocal<Page>();
	private static ThreadLocal<Playwright> tlPlaywright = new ThreadLocal<Playwright>();

	/* ================== GETTERS ================== */

	public static Playwright getPlaywright() {
		return tlPlaywright.get();
	}

	public static Page getPage() {
		return tlPage.get();
	}

	public static BrowserContext getBrowserContext() {
		return tlBrowserContext.get();
	}

	public static Browser getBrowser() {
		return tlBrowser.get();
	}

	/* ================== INIT BROWSER ================== */

	public Page initBrowser(Properties prop) {

		String browserName = prop.getProperty("browser").trim();

		System.out.println("browser name is: " + browserName);

		tlPlaywright.set(Playwright.create());

		switch (browserName.toLowerCase()) {
		case "chrome":
			tlBrowser.set(getPlaywright().chromium()
					.launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome")));

			break;

		case "chromium":
			tlBrowser.set(getPlaywright().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)));

			break;
		case "firefox":
			tlBrowser.set(getPlaywright().firefox().launch(new BrowserType.LaunchOptions().setHeadless(false)));
			break;

		case "safari":
			tlBrowser.set(getPlaywright().webkit().launch(new BrowserType.LaunchOptions().setHeadless(false)));
			break;

		default:
			browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		}
		
		tlBrowserContext.set(getBrowser().newContext());
		tlPage.set(getBrowserContext().newPage());
		getPage().navigate(prop.getProperty("url").trim());
		
		 return getPage();

//		context = browser.newContext();
//		page = context.newPage();
//		page.navigate(prop.getProperty("url").trim());

//		return page;

	}

	/**
	 * This method is used to initialize the properties from config file
	 * 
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
	
	 // ✅ THIS METHOD WAS MISSING
    public static String takeScreenshot(String testName) throws IOException {

    	String path = System.getProperty("user.dir")
                + "/build/screenshots/"
                + testName + "_" + System.currentTimeMillis() + ".png";

        getPage().screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get(path))
                .setFullPage(true));

        return path;
    }

}
