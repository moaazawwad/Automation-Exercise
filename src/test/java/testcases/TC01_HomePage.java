package testcases;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.P01_HomePage;

import static drivers.DriverHolder.getDriver;
import static pages.PageBase.captureScreenshot;
import static testcases.TC02_SignUpOrLoginPage.registerName;

@Epic("Registration")
@Story("User Authentication Flow")
public class TC01_HomePage extends TestBase {

    @Description("Verify homepage loads successfully and contains expected text")
    @Severity(SeverityLevel.CRITICAL)
    @Test(priority = 1, description = "Verify Home Page contains expected text and navigate to SignUp/Login")
    public void verifyHomePageAndClickSignUpOrLogin_P() {
        verifyPageTextExists();
        clickSignupAndLoginButton();
    }

    @Step("Verify that home page contains: 'Full-Fledged practice website for Automation Engineers'")
    public void verifyPageTextExists() {
        String expectedText = "Full-Fledged practice website for Automation Engineers";
        boolean isTextPresent = getDriver().getPageSource().contains(expectedText);

        captureScreenshot(getDriver(), "HomePage_BeforeClick");

        Assert.assertTrue(isTextPresent,
                "❌ Expected text '" + expectedText + "' is missing. Page might not have loaded correctly.");
    }

    @Step("Click on 'SignUp / Login' button")
    public void clickSignupAndLoginButton() {
        new P01_HomePage(getDriver()).clickOnSignUpOrLoginButton();
        captureScreenshot(getDriver(), "ClickedOnLogin_Successfully");
    }

}
