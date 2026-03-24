package org.Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class createTenantPage {
    private Page page;

    // Locators
    //private String tenantManagement=".MuiTypography-root.MuiTypography-body1.MuiListItemText-primary.css-1jjv3gt";

    //private String allTenants="All Tenants";
   // private  String createTenant=".MuiButtonBase-root.MuiButton-root.MuiButton-contained.MuiButton-containedPrimary.MuiButton-sizeMedium.MuiButton-containedSizeMedium.MuiButton-colorPrimary.MuiButton-root.MuiButton-contained.MuiButton-containedPrimary.MuiButton-sizeMedium.MuiButton-containedSizeMedium.MuiButton-colorPrimary.css-1v275i4";
   // private String TenantName = "input[name='tenantName']";
    //private String domain = "input[name='domain']";
    //private String Email = "";


    public createTenantPage(Page page) {
        this.page = page;

    }

    // Parameterized Method
    public void TenantCreation() {

        // Click Tenant Management
        page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName("Tenant Management"))
                .click();

        // Click All Tenants
        Locator allTenants = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("All Tenants"));

        allTenants.waitFor();
        allTenants.click();

        // Wait for Create Tenant button
        Locator createTenant = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Create Tenant"));

        createTenant.waitFor();
        createTenant.click();

    }

    }



