package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class P02_SignUpOrLoginPage extends PageBase {

    public P02_SignUpOrLoginPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    private final By registerNameInput = By.name("name");
    private final By registerMailInput = By.xpath("//input[@data-qa='signup-email']");
    private final By signUpButton = By.xpath("//button[text()='Signup']");
    private final By newUserSignupText = By.xpath("//h2[text()='New User Signup!']");
    private final By loginEmailInput = By.xpath("//input[@data-qa='login-email']");
    private final By loginPasswordInput = By.xpath("//input[@data-qa='login-password']");
    private final By loginButton = By.xpath("//button[@data-qa=\"login-button\"]");
    private final By loginTitle = By.xpath("//h2[text()=\"Login to your account\"]");
    private final By loginFailedMessage = By.xpath("//p[text()=\"Your email or password is incorrect!\"]");

    // Internal state
    private String registeredName;

    // ========== Register Methods ==========

    public P02_SignUpOrLoginPage enterRegisterName(String name) {
        WebElement nameField = shortWait(driver).until(
                ExpectedConditions.visibilityOfElementLocated(registerNameInput)
        );
        nameField.sendKeys(name);
        this.registeredName = name;
        return this;
    }

    public P02_SignUpOrLoginPage enterRegisterMail(String mail) {
        WebElement mailField = shortWait(driver).until(
                ExpectedConditions.visibilityOfElementLocated(registerMailInput)
        );
        mailField.sendKeys(mail);
        return this;
    }

    public P02_SignUpOrLoginPage clickOnSignUp() {
        WebElement button = shortWait(driver).until(
                ExpectedConditions.elementToBeClickable(signUpButton)
        );
        button.click();
        return this;
    }

    public String getNewUserSignupText() {
        return shortWait(driver).until(
                ExpectedConditions.visibilityOfElementLocated(newUserSignupText)
        ).getText();
    }

    public String getRegisteredName() {
        return this.registeredName;
    }

    // ========== Login Methods ==========

    public P02_SignUpOrLoginPage enterLoginEmail(String email) {
        WebElement emailField = shortWait(driver).until(
                ExpectedConditions.visibilityOfElementLocated(loginEmailInput)
        );
        emailField.clear();
        emailField.sendKeys(email);
        return this;
    }

    public P02_SignUpOrLoginPage enterLoginPassword(String password) {
        WebElement passwordField = shortWait(driver).until(
                ExpectedConditions.visibilityOfElementLocated(loginPasswordInput)
        );
        passwordField.clear();
        passwordField.sendKeys(password);
        return this;
    }

    public P01_HomePage clickOnLoginButton() {
        WebElement button = shortWait(driver).until(
                ExpectedConditions.elementToBeClickable(loginButton)
        );
        button.click();
        return new P01_HomePage(driver); // Assuming login redirects to homepage
    }
    public String getLoginFailedMessage() {
        return shortWait(driver).until(
                ExpectedConditions.visibilityOfElementLocated(loginFailedMessage)
        ).getText();
    }

    public boolean isLoginTileDisplayed() {
        WebElement title = longWait(driver).until(
                ExpectedConditions.visibilityOfElementLocated(loginTitle)
        );
        return title.isDisplayed();
    }
}
