package org.Pages;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class MailNatorPage {
    private Page page;

        public MailNatorPage(Page page) {
            this.page = page;
        }

    public String fetchActivationLink(String email) {

        String inbox = email.split("@")[0];

        page.navigate("https://www.mailinator.com/v4/public/inboxes.jsp?to=" + inbox);

        // Wait for inbox to load completely
        page.waitForLoadState();

        // Wait for email row to appear (increase timeout if needed)
        Locator emailRow = page.locator("//td[contains(text(),'Activate') or contains(text(),'Secufusion')]").first();
        emailRow.waitFor(new Locator.WaitForOptions().setTimeout(60000));

        // Click the email
        emailRow.click();

        // Wait for iframe to be attached
        FrameLocator frame = page.frameLocator("iframe[name='html_msg_body']");

        // Wait for link inside iframe
        Locator activationLink = frame.locator("a").first();
        activationLink.waitFor(new Locator.WaitForOptions().setTimeout(60000));

        return activationLink.getAttribute("href");
    }
}

