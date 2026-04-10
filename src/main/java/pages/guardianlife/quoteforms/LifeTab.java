package pages.guardianlife.quoteforms;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LifeTab {
	Page page;

	private final Locator genderSelect;
	private final Locator useCigarettesSelect;
	private final Locator ageInput;
	private final Locator annualIncomeInput;

	public LifeTab(Page page) {
		this.page = page;
		genderSelect = page.locator("#gender-listbox-button");
		//genderSelect = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Gender"));
		// useCigarettesSelect = page.locator("#smoker-listbox-button");
		useCigarettesSelect = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Do you use cigarettes or e"));
		ageInput = page.locator("#age");
		annualIncomeInput = page.locator("#income");
	}

	public void selectGender(String gender) {
		String genderSelection = gender.equalsIgnoreCase("male") ? "Male" : "Female";
		System.out.println(genderSelection);
		genderSelect.click();
		page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(genderSelection).setExact(true)).click();;
	}

	public void setSmokingStatus(String doYouSmoke) {
		String smokeSelection = doYouSmoke.equalsIgnoreCase("yes") ? "Yes" : "No";
		useCigarettesSelect.click();
		page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(smokeSelection).setExact(true)).click();
	}

	public void enterAge(String age) {
		ageInput.fill(age);
	}

	public void enterAnnualIncome(String annualIncome) {
		annualIncomeInput.fill(annualIncome);
	}

	private void clickGetAQuoteButton() {
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Get a Quote - Life Insurance")).click();
	}
	
	public void submitLifeQuote(String gender, String doYouSmoke, String age, String annualIncome) {
		selectGender(gender);
		setSmokingStatus(doYouSmoke);
		enterAge(age);
		enterAnnualIncome(annualIncome);
		clickGetAQuoteButton();
	}

}
