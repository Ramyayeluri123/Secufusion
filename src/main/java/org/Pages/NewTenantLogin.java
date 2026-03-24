package org.Pages;

import com.microsoft.playwright.Page;

public class NewTenantLogin {

        private Page page;

        public NewTenantLogin(Page page) {
            this.page = page;
        }

        public void login(String email, String password) {

            page.fill("#email", email);
            page.fill("#password", password);

            page.click("button:has-text('Login')");

            page.waitForURL("**/dashboard");
        }
    }


