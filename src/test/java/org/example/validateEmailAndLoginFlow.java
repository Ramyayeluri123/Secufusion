package org.example;


import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import org.Pages.LoginPage;
import org.Pages.MailNatorPage;
import org.Pages.SetPasswordPage;
import org.example.base.BaseTest;
import org.example.models.TenantData;
import org.example.utils.TenantDataFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

@Test
    public class validateEmailAndLoginFlow extends BaseTest {
    public void mailVerification() throws InterruptedException {


        TenantData t = TenantDataFactory.createTenant();

        // Tenant already created before this step
        BrowserContext mailContext = browser.newContext();
        Page mailPage = mailContext.newPage();

        MailNatorPage mailinatorPage = new MailNatorPage(mailPage);
        SetPasswordPage setPasswordPage = new SetPasswordPage(page);
        LoginPage loginPage = new LoginPage(page);

        // 1️⃣ Fetch activation link
        String activationLink = mailinatorPage.fetchActivationLink(t.businessEmail);

        // 2️⃣ Navigate to link
        page.navigate(activationLink);

        // 3️⃣ Set password
        String password = "Test@123";
        setPasswordPage.setPassword(password);

        // 4️⃣ Login
        loginPage.login(t.businessEmail, password);

        // 5️⃣ Validate
        Assert.assertTrue(page.url().contains("dashboard"));

    }
}

