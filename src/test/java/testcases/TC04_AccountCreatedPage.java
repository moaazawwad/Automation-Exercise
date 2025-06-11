package testcases;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.P01_HomePage;
import pages.P04_AccountCreatedPage;

import static drivers.DriverHolder.getDriver;
import static pages.P01_HomePage.isUserDisplayed;
import static pages.PageBase.captureScreenshot;
import static testcases.TC02_SignUpOrLoginPage.registerName;
import static testcases.TC02_SignUpOrLoginPage.registerName;

public class TC04_AccountCreatedPage extends TestBase {

    @Test(priority = 1, description = "Verify 'ACCOUNT CREATED!' message and click Continue")
    @Description("Validate that the 'ACCOUNT CREATED!' message is displayed after completing registration, then click Continue to proceed")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyAccountCreatedAndClickContinue()  {
        P04_AccountCreatedPage accountCreatedPage = new P04_AccountCreatedPage(getDriver());

        String actualText = accountCreatedPage.getAccountCreatedText();
        captureScreenshot(getDriver(), "AccountCreatedMessage");

        Assert.assertEquals(actualText, "ACCOUNT CREATED!", "❌ 'ACCOUNT CREATED!' message not found.");
        accountCreatedPage.clickContinueButton().clickOnDeleteAccount();
        boolean isUsernameDisplayed = isUserDisplayed;

        Assert.assertTrue(isUsernameDisplayed,"User Name not disable");
        captureScreenshot(getDriver(), "ClickedContinueAfterCreation");

    }





}
