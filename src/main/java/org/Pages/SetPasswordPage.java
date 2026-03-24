package org.Pages;

import com.microsoft.playwright.Page;

public class SetPasswordPage {


        private Page page;

        public SetPasswordPage(Page page) {
            this.page = page;
        }

        public void setPassword(String password) {

            page.fill("#password", password);
            page.fill("#confirmPassword", password);

            page.click("button:has-text('Set Password')");

            page.waitForURL("**/login");
        }
    }



