package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static drivers.DriverHolder.getDriver;

public class P04_AccountCreatedPage extends PageBase {

    public P04_AccountCreatedPage(WebDriver driver) {
        super(driver);
    }

    private final By accountCreatedText = By.tagName("b");
    private final By continueButton = By.xpath("//a[@data-qa='continue-button']");

    public String getAccountCreatedText() {
        WebElement element = shortWait(getDriver()).until(
                ExpectedConditions.visibilityOfElementLocated(accountCreatedText)
        );
        return element.getText();
    }

    public P01_HomePage clickContinueButton() {
        shortWait(getDriver()).until(
                ExpectedConditions.elementToBeClickable(continueButton)
        ).click();
        return new P01_HomePage(getDriver());
    }
}