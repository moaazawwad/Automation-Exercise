package testcases;

import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.P01_HomePage;
import pages.P02_SignUpOrLoginPage;
import retryTest.MyRetry;

import static drivers.DriverHolder.getDriver;
import static pages.PageBase.captureScreenshot;
import static util.Utility.generateRandomEmail;
import static util.Utility.generateRandomName;

public class TC02_SignUpOrLoginPage extends TestBase{
  static String registerName = generateRandomName(10);
    String registermail =generateRandomEmail();
    String userName = "moaz";
    String email = "moaazawwad@gmail.com";
    String password = "123123";

    @Test(priority = 1,description = "Validate new user Sign Up text is displayed")
    public void verifySignupPageVisable()  {
      String txt = new P02_SignUpOrLoginPage(getDriver()).getNewUserSignupText();
      Assert.assertEquals("New User Signup!", txt);
    }

    @Test(priority = 2, description = "Sign up new user with valid data")
    public void isNewUserSignUpTextDisplayed_P()  {
//        new P02_SignUpOrLoginPage(getDriver()).enterRigisterName(rigisterName).enterRigisterMail(rigistermail).clickOnSignUp();

        enterRegistrationName();
        enterRegistrationEmail();
        clickSignUpButton();
        // capture screenshot
        captureScreenshot(getDriver(),"signupSuccessfully");

    }

    @Step("hi")
    public void enterRegistrationName(){
        new P02_SignUpOrLoginPage(getDriver()).enterRegisterName(registerName);
    }
    @Step("hi2")
    public void enterRegistrationEmail(){
        new P02_SignUpOrLoginPage(getDriver()).enterRegisterMail(registermail);
    }
    @Step("hi3")
    public void clickSignUpButton(){
        new P02_SignUpOrLoginPage(getDriver()).clickOnSignUp();
    }


    @Test(priority = 3,description = "Validate Login to your account user Sign Up text is displayed")
    public void verifyLoginToYourAccount()  {
        String txt = new P02_SignUpOrLoginPage(getDriver()).getNewUserSignupText();
        Assert.assertEquals("New User Signup!", txt);
    }

    @Test(priority = 4, description = "Sign up new user with valid data")
    public void loginWithValidData_P()  {

    boolean isLoginTileDisplayed = new P02_SignUpOrLoginPage(getDriver()).isLoginTileDisplayed();
        Assert.assertTrue(isLoginTileDisplayed, "New User Signup!");

        boolean isUsernameDisplayed = new P02_SignUpOrLoginPage(getDriver())
                 .enterLoginEmail(email)
                 .enterLoginPassword(password)
                 .clickOnLoginButton()
                 .isUsernameDisplayed();

        Assert.assertTrue(isUsernameDisplayed,"User Name not disable");

    }

    @Test(priority = 5, description = "Sign up new user with valid data")
    public void loginWithInvalidData_N()  {

        boolean isLoginTileDisplayed = new P02_SignUpOrLoginPage(getDriver()).isLoginTileDisplayed();
        Assert.assertTrue(isLoginTileDisplayed, "New User Signup!");

        new P02_SignUpOrLoginPage(getDriver())
                .enterLoginEmail("wrongeEmail@gmail.com")
                .enterLoginPassword("wrongePassword")
                .clickOnLoginButton();
        //                 .clickOnDeleteAccount();

       String failedloginMessage = new P02_SignUpOrLoginPage(getDriver()).getLoginFailedMessage();

        Assert.assertEquals(failedloginMessage, "Your email or password is incorrect!","Message not displayed");

    }

    @Test(priority = 6, description = "Login, Logout, Check is login page opened")
    public void loginWithValidDataAndLogout_P() {
        boolean isLoginTileDisplayed = new P02_SignUpOrLoginPage(getDriver()).isLoginTileDisplayed();
        Assert.assertTrue(isLoginTileDisplayed, "New User Signup!");

       new P02_SignUpOrLoginPage(getDriver())
                .enterLoginEmail(email)
                .enterLoginPassword(password)
                .clickOnLoginButton().clickOnLogoutButton();

        String expectedUrl = "https://automationexercise.com/login";
        String actualUrl = getDriver().getCurrentUrl();

        Assert.assertEquals(actualUrl, expectedUrl, "❌ URL does not match the expected login page.");
    }
}
