package pages.guardianlife;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import core.BasePage;
import pages.guardianlife.quoteforms.LifeTab;

public class HomePage extends BasePage {
	protected Page page;
	
	private final Locator tagline;
	private final Locator lifeQuoteTab;
	private LifeTab lifeTab;
	
	public HomePage(Page page) {
		super(page);
		lifeTab = new LifeTab(page);
		this.page = page;
		tagline = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Well‑being, inspired"));
		lifeQuoteTab = page.getByRole(AriaRole.TAB, new Page.GetByRoleOptions().setName("Life"));
	}

    // The "Readiness" check
    public void waitForPageLoaded() {
        // wait for a key element that defines the page is ready to use.
    	tagline.waitFor(); 
    }
	
	public void navigateTo(String url) {
		page.navigate(url);
		waitForPageLoaded();
	}
	
	public LifeTab getLifeTab() {
		return lifeTab;
	}
	
	public void openLifeQuoteTab() {
		lifeQuoteTab.click();
	}
}
