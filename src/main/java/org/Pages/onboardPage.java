package org.Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;

import java.nio.file.Paths;

public class onboardPage {
    private Page page;
    private Locator Humberg;

    public onboardPage(Page page) {
        this.page = page;

    }

    public void Overviewdashboard() {
        page.setDefaultTimeout(90000);

        // Locator menuButton = page.getByRole(AriaRole.BUTTON).first();
        //menuButton.click();
        //page.waitForLoadState(LoadState.NETWORKIDLE);


        // Humberg= page.getByLabel("Collapse Sidebar");
        // Humberg.click();

        //page.getByPlaceholder("Search tenants, users").waitFor();

       // page.getByLabel("Collapse Sidebar").click();
        page.locator("header").getByRole(AriaRole.BUTTON).first().click();
    }


}

        // this locator has 64 buttons so first we have clicked from the list of buttons
        //page.locator("//button[@aria-label='Collapse Sidebar']//*[name()='svg']").click();


