package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class P01_HomePage extends PageBase {

    public P01_HomePage(WebDriver driver) {
        super(driver);
    }

    // Locators
    private final By signUpOrLoginButton = By.xpath("//a[@href='/login']");
    private final By usernameText = By.xpath("//div[@class='shop-menu pull-right']//a[contains(text(),'Logged in as')]/b");
    private final By homePageTitle = By.xpath("//h2[text()=\"Full-Fledged practice website for Automation Engineers\"]");
    private final By deleteAccount = By.xpath("//a[@href=\"/delete_account\"]");
    private final By logoutButton = By.xpath("//a[@href='/logout']");

    static public boolean isUserDisplayed = false;

    // Actions
    public P01_HomePage clickOnSignUpOrLoginButton() {
        WebElement button = shortWait(driver).until(
                ExpectedConditions.elementToBeClickable(signUpOrLoginButton)
        );
        button.click();
        return this;
    }

    public boolean isUsernameDisplayed() {
        By dynamicUsernameLocator = By.xpath("//*[@id='header']/div/div/div/div[2]/div/ul/li[10]/a/b");
            WebElement userElement = longWait(driver).until(
                    ExpectedConditions.visibilityOfElementLocated(dynamicUsernameLocator)
            );
        return userElement.isDisplayed();
    }

    public P01_HomePage clickOnDeleteAccount() {
        isUserDisplayed = isUsernameDisplayed();

        WebElement button = shortWait(driver).until(
                ExpectedConditions.elementToBeClickable(deleteAccount)
        );
        button.click();
        return this;
    }
    public P01_HomePage clickOnLogoutButton() {
        isUserDisplayed = isUsernameDisplayed();

        WebElement button = shortWait(driver).until(
                ExpectedConditions.elementToBeClickable(logoutButton)
        );
        button.click();
        return this;
    }
//    public boolean isTileDisplayed() {
//        WebElement title = longWait(driver).until(
//                ExpectedConditions.visibilityOfElementLocated(homePageTitle)
//        );
//        return title.isDisplayed();
//    }
}
