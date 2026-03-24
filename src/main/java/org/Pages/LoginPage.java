package org.Pages;

import com.microsoft.playwright.Page;

import java.nio.file.Paths;

public class LoginPage {

    private Page page;

    // Locators
    private String username = "#username";
    private String password = "#password";
    private String SignBtn = "#kc-login";


    public LoginPage(Page page) {
        this.page = page;
        //page.screenshot(new Page.ScreenshotOptions()
            //    .setPath(Paths.get("launchCheck.png")));

    }

    // Parameterized Method
    public void login(String user, String pass) throws InterruptedException {

        page.fill(username, user);
        page.fill(password, pass);
        page.click(SignBtn);
       // page.waitForURL("**motivitylabs.net**");

        // EVEN STRONGER (recommended)
        //page.getByPlaceholder("Search tenants, users").waitFor();
    }
}
