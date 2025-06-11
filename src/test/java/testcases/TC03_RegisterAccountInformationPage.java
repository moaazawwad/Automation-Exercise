package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.P03_RegisterAccountInformationPage;

import static drivers.DriverHolder.getDriver;
import static pages.PageBase.captureScreenshot;
import static util.Utility.*;

public class TC03_RegisterAccountInformationPage extends TestBase {

    String password = "123123";
    int day = generateRandomNumber(31);
    String firstName = generateRandomName(10);
    String lastName = generateRandomName(10);
    String company = generateRandomName(10);
    String address1 = generateRandomAddress();
    String address2 = generateRandomAddress();
    String country = generateRandomCountry();

    @Test(priority = 1, description = "Verify 'ENTER ACCOUNT INFORMATION' section is displayed")
    public void verifyAccountInformationSectionVisible() {
        String actualText = new P03_RegisterAccountInformationPage(getDriver()).getAccountInformationTitleText();
        captureScreenshot(getDriver(), "AccountInformationSectionVisible");
        Assert.assertEquals(actualText, "ENTER ACCOUNT INFORMATION", "❌ 'ENTER ACCOUNT INFORMATION' text not found.");
    }

    @Test(priority = 2, description = "Fill out registration form and submit successfully")
    public void fillAndSubmitRegistrationForm() {
        new P03_RegisterAccountInformationPage(getDriver())
                .enterPassword(password)
                .selectDay(day)
                .selectRandomMonth()
                .selectRandomYear()
                .clickCheckBox()
                .enterFirstName(firstName)
                .enterLastName(lastName)
                .enterCompany(company)
                .enterAddress1(address1)
                .enterAddress2(address2)
                .selectCountry(country)
                .enterState("state")
                .enterCity("city")
                .enterZipCode("12345")
                .enterMobileNumber("01033226145")
                .clickCreateAccount();

        captureScreenshot(getDriver(), "RegistrationFormSubmitted");
    }
}
