package pages.guardianlife;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class HeaderComponent {
	protected Page page;

	// Search component
	private final Locator loginButton;
	private final Locator searchIcon;
	private final Locator searchBox;
	private final Locator closeSearchModal;

    // Top level navigation menus
    private final Locator insuranceTab;
    private final Locator investmentsTab;

    // Insurance sub-menu links
    private String insuranceSubMenus;
    private final Locator lifeInsuranceLink;
    private final Locator disabilityInsuranceLink;
    private final Locator dentalInsuranceLink;
    
	public HeaderComponent(Page page) {
		this.page = page;
		
		// Top level navigation menus
        this.insuranceTab = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Insurance").setExact(true));
        this.investmentsTab = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Investments").setExact(true));

        // Insurance sub-menus links
        insuranceSubMenus = "a[class*='sub-navigation_nav-link'][aria-label='%s']";
        this.lifeInsuranceLink = page.locator("a[class*='sub-navigation_nav-link'][aria-label='Life insurance']");
        this.disabilityInsuranceLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Disability insurance"));
        this.dentalInsuranceLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Dental insurance"));

        // Search components 
		loginButton = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Log in - opens in a new window"));
		searchIcon = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("search"));
		searchBox = page.locator("#search");
		closeSearchModal = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close modal"));
	}

	// Search component
	
	public void clickSearchIcon() {
		searchIcon.click();
	}

	public void enterSearchText(String text) {
		searchBox.fill(text);
	}

	public void enterSearchTextAndPressEnter(String text) {
		searchBox.fill(text);
		searchBox.press("Enter");
	}

	public void closeSearchModal() {
		closeSearchModal.click();
	}
	
	public void clickLoginButton() {
		loginButton.click();
	}

    // High-level "Action" method
    public void selectInsuranceOption(String optionName) {
        insuranceTab.hover();
        page.locator(String.format(insuranceSubMenus, optionName)).click();
    }
	
}
