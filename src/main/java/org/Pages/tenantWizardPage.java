package org.Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.example.enums.AddonType;
import org.example.enums.BillingCycle;
import org.example.models.TenantData;

public class tenantWizardPage {

    public Page page;

    // Locators
    public Locator tenantName;
    public Locator domain;
    public Locator businessEmail;
    public Locator phoneNumber;
    public Locator organizationTypeDropdown;

    // Address
    public Locator addressLine1;
    public Locator addressLine2;
    public Locator city;
    public Locator state;
    public Locator postalCode;
    public Locator BillingCheckbox;

    // Contact
    public Locator firstName;
    public Locator lastName;
    public Locator contactEmail;
    public Locator contactPhone;
    public Locator continueBtn;
    public Locator billingAddressAccordion;
    // private Locator createOrgBtn;
    public Locator LastctnButton;


    public tenantWizardPage(Page page) {
        this.page = page;
        initLocators(); // ALWAYS initialize here

    }

    public void initLocators() {
        tenantName = page.locator("input[name='tenantName']");
        domain = page.locator("input[name='domain']");
        businessEmail = page.locator("input[type='email']");
        phoneNumber = page.locator("input[name='phoneNo']");
        // organizationTypeDropdown =
        //    page.locator("input[placeholder='Select Type']");
       // continueBtn = page.getByRole(
             //   AriaRole.BUTTON,
              //  new Page.GetByRoleOptions().setName("Continue")
      //  );


        // Address
        addressLine1 = page.locator("input[name='temporaryAddress.addressLine1']");
        addressLine2 = page.locator("input[name='temporaryAddress.addressLine2']");
        city = page.locator("input[name='temporaryAddress.city']");
        state = page.locator("input[name='temporaryAddress.state']");
        postalCode = page.locator("input[name='temporaryAddress.postalCode']");
       // continueBtn=page.locator(".MuiButtonBase-root.MuiButton-root.MuiButton-text.MuiButton-textPrimary.MuiButton-sizeMedium.MuiButton-textSizeMedium.MuiButton-colorPrimary.MuiButton-root.MuiButton-text.MuiButton-textPrimary.MuiButton-sizeMedium.MuiButton-textSizeMedium.MuiButton-colorPrimary.css-1weu6an");
        billingAddressAccordion =
                page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName("Billing Address"));

        organizationTypeDropdown =
                page.locator("input[placeholder='Select Type']");
        BillingCheckbox = page.getByRole(AriaRole.CHECKBOX,
                new Page.GetByRoleOptions().setName("Same as Company Address"));
        // BillingCheckbox.waitFor();
        firstName = page.locator("input[name='adminFirstName']");
        lastName = page.locator("input[name='adminLastName']");
        contactEmail = page.locator("input[name='adminEmail']");
        contactPhone = page.locator("input[name='adminPhoneNumber']");


        //continueBtn = page.getByRole(
        //    AriaRole.BUTTON,
        //    new Page.GetByRoleOptions().setName("Continue")
        // );
    }

    //-----------------------------------------
    // Helper Methods
    //-----------------------------------------

    public void clickContinue() {
        page.locator(".MuiBackdrop-root").waitFor(
                new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.HIDDEN)
                        .setTimeout(60000)
        );

        // Locate the first visible & enabled Continue button
        Locator continueBtn = page.locator("button:has-text('Continue'):not([disabled])").first();

        // Wait until it is visible AND enabled
        continueBtn.waitFor(
                new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(120000)
        );

        // Click the button
        continueBtn.click();

        // Small wait for the page/DOM to update before next step
        page.waitForTimeout(1000);    }
    public void fillTenantInfo(TenantData t) {
        tenantName.fill(t.tenantName);
        domain.fill(t.domain);
        businessEmail.fill(t.businessEmail);
        phoneNumber.fill(t.phone);
    }


    public void selectOrganizationType(String organizationType) {
        organizationTypeDropdown.waitFor(
                new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE)
        );

        organizationTypeDropdown.click();
        organizationTypeDropdown.fill(organizationType);

        // wait until dropdown options appear
        Locator option = page.locator("ul[role='listbox'] li")
                .filter(new Locator.FilterOptions()
                        .setHasText(organizationType))
                .first();

        option.click();
        // Click SSO Type dropdown
        page.locator("input[placeholder='Select SSO type']").click();

// Wait for dropdown options
        page.waitForSelector("li");

// Click AZURE option
        page.locator("li:has-text('AZURE')").click();
    }


    public void fillAddress(TenantData t) {

        addressLine1.fill(t.address);
        addressLine2.fill("Suite 100"); // optional
        city.fill(t.city);
        state.fill(t.state);
        postalCode.fill(t.postalCode);
       // billingAddressAccordion.click();
        page.locator("//*[contains(text(),'Billing Address')]").click();
        BillingCheckbox.click();
    }

    public void fillContact(TenantData t) {
        firstName.fill(t.firstName);
        firstName.press("Tab");
        lastName.fill(t.lastName);
        lastName.press("Tab");
        contactEmail.fill(t.contactEmail);
        contactEmail.press("Tab");
        contactPhone.fill(t.contactPhone);
        // ⭐ MOST IMPORTANT LINE
        contactPhone.press("Tab");
    }


    public void selectSubscription(TenantData t) {

        page.locator(".MuiBackdrop-root")
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.HIDDEN)
                        .setTimeout(60000));

        String packageText = t.packageType.getValue();

        Locator packageCard = page.locator("div.MuiStack-root")
                .filter(new Locator.FilterOptions()
                        .setHas(page.locator("h6").filter(
                                new Locator.FilterOptions().setHasText(packageText)
                        )))
                .first();

        packageCard.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(60000));

        packageCard.scrollIntoViewIfNeeded();
        packageCard.click();   // ❌ remove force

    }



    public void selectBillingCycle(BillingCycle cycle) {

        String cycleText = cycle.getValue(); // Monthly, Quarterly etc.
        page.locator("text=Monthly")
                .waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(60000));

        // Locate billing card by visible heading text
        Locator billingCard = page.locator("div.MuiBox-root.css-154j0d4")
                .filter(new Locator.FilterOptions()
                        .setHasText(cycleText))
                .first();

        billingCard.scrollIntoViewIfNeeded();
        billingCard.click();
    }
    public void clickCreateOrganization() {

        Locator btn = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Create Organization")
                        .setExact(true));

        btn.waitFor();
        page.waitForLoadState(LoadState.NETWORKIDLE);
        btn.scrollIntoViewIfNeeded();
        btn.click(new Locator.ClickOptions().setTrial(true));
        btn.click(new Locator.ClickOptions().setForce(true));
    }




//-----------------------------------------
// MASTER METHOD (What tests should call)
//-----------------------------------------

    public void createTenant(TenantData t) throws InterruptedException {
        fillTenantInfo(t);
        selectOrganizationType(t.organizationType);
        fillAddress(t);
        clickContinue();
        Thread.sleep(3000);
        fillContact(t);
        Thread.sleep(3000);
        clickContinue();
        selectSubscription(t);
        selectBillingCycle(t.billingCycle);

        Thread.sleep(3000);
     clickContinue();


        page.waitForSelector("text=Review & Create");
        clickCreateOrganization(); // Step 4 → Review & Create
        Thread.sleep(3000);

    }
}


