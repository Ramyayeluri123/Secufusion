package org.example;

import org.Pages.*;


import org.example.base.BaseTest;
import org.example.models.TenantData;
import org.example.utils.TenantDataFactory;
import org.testng.annotations.Test;
import org.example.enums.Region;



@Test
public class TestClass extends BaseTest {


    public void loginTest() throws InterruptedException {

        LoginPage loginPage = new LoginPage(page);
        overviewPage overviewPage=new overviewPage(page);
        onboardPage onboardPage=new onboardPage(page);
        loginPage.login(
                //"no-reply@agenticworkspace.ai",
                "softwareadmin",
                "Admin@123"
        );
       onboardPage.Overviewdashboard();
       // overviewPage.Overview();
        createTenantPage createTenantPage=new createTenantPage(page);
        createTenantPage.TenantCreation();

        TenantData tenant =
                TenantDataFactory.createTenant();

        // Call wizard
        tenantWizardPage tenantwizardpage =new tenantWizardPage(page);

        tenantwizardpage.createTenant(tenant);

    }
}
