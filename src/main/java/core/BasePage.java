package core;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import pages.guardianlife.HeaderComponent;

public class BasePage {
	protected static Playwright playwright;
	protected static Browser browser;
	protected static BrowserContext browserContext;
	protected static Page page;

	public HeaderComponent header;

	public BasePage(Page page) {
		this.page = page;
		this.header = new HeaderComponent(page);
	}

	public static void quitBrowser() {
		if (page != null) {
			browserContext.close();
			page.close();
		}

		if (browser != null)
			browser.close();

		if (playwright != null)
			playwright.close();
	}

}
