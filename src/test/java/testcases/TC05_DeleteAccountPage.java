package testcases;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.P05_DeleteAccountPage;

import static drivers.DriverHolder.getDriver;
import static pages.PageBase.captureScreenshot;

public class TC05_DeleteAccountPage extends TestBase {

    @Test(priority = 1, description = "Verify 'ACCOUNT DELETED!' message and click Continue")
    @Description("Validate that the 'ACCOUNT DELETED!' message is displayed after completing deleting the account, then click Continue to proceed")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyAccountDeletedAndClickContinue()  {
        P05_DeleteAccountPage accountDeletedPage = new P05_DeleteAccountPage(getDriver());

        String actualText = accountDeletedPage.getAccountDeletedText();
        captureScreenshot(getDriver(), "AccountDeletedMessage");

        Assert.assertEquals(actualText, "ACCOUNT DELETED!", "❌ 'ACCOUNT DELETED!' message not found.");
    }
}