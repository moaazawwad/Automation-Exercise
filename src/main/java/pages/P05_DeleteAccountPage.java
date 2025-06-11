package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static drivers.DriverHolder.getDriver;

public class P05_DeleteAccountPage extends PageBase{

    public P05_DeleteAccountPage(WebDriver driver) {
        super(driver);
    }

    private final By accountDeletedText = By.xpath("//b[text()=\"Account Deleted!\"]");
    private final By continueButton = By.xpath("//a[@data-qa='continue-button']");

    public String getAccountDeletedText() {
        WebElement element = shortWait(getDriver()).until(
                ExpectedConditions.visibilityOfElementLocated(accountDeletedText)
        );
        return element.getText();
    }

}
