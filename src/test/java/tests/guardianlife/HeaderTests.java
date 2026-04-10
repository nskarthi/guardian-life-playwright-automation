package tests.guardianlife;

import java.awt.Dimension;
import java.awt.Toolkit;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import core.BaseTest;
import pages.guardianlife.HeaderComponent;
import pages.guardianlife.HomePage;

public class HeaderTests extends BaseTest {

	String url = "https://www.guardianlife.com/";
	Playwright playwright;
	Browser browser;
	BrowserContext browserContext;
	Page page;

	@BeforeMethod
	public void setUp() {
		Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
		int width = (int) dimension.getWidth();
		int height = (int) dimension.getHeight();

		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		browserContext = browser.newContext(new Browser.NewContextOptions().setViewportSize(width, height));
		page = browserContext.newPage();
	}

	@Test(description = "Validate that search modal is accessible")
	public void search_component_ui_test() throws InterruptedException {
		HomePage homePage = new HomePage(page);
		HeaderComponent header = new HeaderComponent(page);

		homePage.navigateTo(url);
		header.selectInsuranceOption("Enrollment");
		page.getByRole(AriaRole.HEADING,
				new Page.GetByRoleOptions().setName("Benefits enrollment solutions").setLevel(1)).isVisible();
	}

	@Test(description = "Validate top level menu accessibility")
	public void top_menu_accessibility_test() {
		HomePage homePage = new HomePage(page);
		HeaderComponent header = new HeaderComponent(page);

		homePage.navigateTo(url);
		header.clickSearchIcon();
		header.enterSearchText("claims");
		header.closeSearchModal();
	}

	@AfterMethod
	public void quitBrowser() {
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
