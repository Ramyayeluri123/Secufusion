package org.Pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;

import java.nio.file.Paths;

public class overviewPage {
    private Page page;

    private String Tenant_overview = "//span[@class='MuiTypography-root MuiTypography-body1 MuiListItemText-primary css-152w3fo']";

    public overviewPage(Page page) {
        this.page = page;
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("Tenant_overview_page.png")));

    }

    public void Overview() throws InterruptedException {

        page.click(Tenant_overview);

    }
}