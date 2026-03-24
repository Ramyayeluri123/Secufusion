package org.example.base;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.nio.file.Paths;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeTest
    public void setUp() {

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)

        );


        context = browser.newContext(
                new Browser.NewContextOptions()
                     .setRecordVideoDir(Paths.get("videos/"))
                      .setRecordVideoSize(1280, 720)
        );

        page = context.newPage();

        // VERY IMPORTANT FOR INTERNAL APPS
       // page.setDefaultNavigationTimeout(90000);
       // page.setDefaultTimeout(60000);


        launchApplication();
    }


    //  Create reusable launch method
    public void launchApplication() {

        page.navigate(

                "https://master.motivitylabs.net",
               //"https://auth.agenticworkspace.ai/realms/secufusion/protocol/openid-connect/auth?client_id=secufusion&redirect_uri=https%3A%2F%2Fmaster.agenticworkspace.ai%2Flogin&state=38abe999-e325-40d7-b0db-d966d8124241&response_mode=fragment&response_type=code&scope=openid&nonce=01f2d9c8-846f-4a76-9b9e-7f2520a21398&code_challenge=fJXgPec5JIgtihnByqV2WLb3SfmGiWl1Vzhv4Dzeago&code_challenge_method=S256",
                new Page.NavigateOptions()
                        .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)

        );

        // VERIFY APPLICATION OPENED
        page.waitForSelector("input");  // login textbox

        System.out.println("✅ Application Launched Successfully");
        System.out.println("URL -> " + page.url());
        System.out.println("TITLE -> " + page.title());


        // Debug screenshot (VERY powerful)
       // page.screenshot(new Page.ScreenshotOptions()
               // .setPath(Paths.get("launch.png")));
    }


    @AfterTest
    public void tearDown() {

       if (context != null)
            context.close();   // MUST for video save

        if (browser != null)
           browser.close();

        if (playwright != null)
           playwright.close();
   }


}
