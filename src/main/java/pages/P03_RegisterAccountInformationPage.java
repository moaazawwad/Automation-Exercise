package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class P03_RegisterAccountInformationPage extends PageBase {

    public P03_RegisterAccountInformationPage(WebDriver driver) {
        super(driver);
    }

    private final By passwordText = By.id("password");
    private final By yearSelect = By.id("years");
    private final By monthSelect = By.id("months");
    private final By daySelect = By.id("days");
    private final By checkBoxSelect = By.xpath("//input[@type='checkbox']");
    private final By firstNameText = By.id("first_name");
    private final By lastNameText = By.id("last_name");
    private final By companyText = By.id("company");
    private final By address1Text = By.id("address1");
    private final By address2Text = By.id("address2");
    private final By countryText = By.id("country");
    private final By stateText = By.id("state");
    private final By cityText = By.id("city");
    private final By zipCodeText = By.id("zipcode");
    private final By mobileNumberText = By.id("mobile_number");
    private final By createAccountButton = By.xpath("//button[@data-qa='create-account']");
    private final By accountInformationTitleText = By.xpath("//b[text()='Enter Account Information']");

    public P03_RegisterAccountInformationPage enterPassword(String pass) {
        shortWait(driver).until(ExpectedConditions.visibilityOfElementLocated(passwordText)).sendKeys(pass);
        return this;
    }

    public P03_RegisterAccountInformationPage enterFirstName(String name) {
        shortWait(driver).until(ExpectedConditions.visibilityOfElementLocated(firstNameText)).sendKeys(name);
        return this;
    }

    public P03_RegisterAccountInformationPage enterLastName(String name) {
        shortWait(driver).until(ExpectedConditions.visibilityOfElementLocated(lastNameText)).sendKeys(name);
        return this;
    }

    public P03_RegisterAccountInformationPage enterCompany(String company) {
        shortWait(driver).until(ExpectedConditions.visibilityOfElementLocated(companyText)).sendKeys(company);
        return this;
    }

    public P03_RegisterAccountInformationPage enterAddress1(String address) {
        shortWait(driver).until(ExpectedConditions.visibilityOfElementLocated(address1Text)).sendKeys(address);
        return this;
    }

    public P03_RegisterAccountInformationPage enterAddress2(String address) {
        shortWait(driver).until(ExpectedConditions.visibilityOfElementLocated(address2Text)).sendKeys(address);
        return this;
    }

    public P03_RegisterAccountInformationPage selectCountry(String country) {
        shortWait(driver).until(ExpectedConditions.visibilityOfElementLocated(countryText)).sendKeys(country);
        return this;
    }

    public P03_RegisterAccountInformationPage enterState(String state) {
        shortWait(driver).until(ExpectedConditions.visibilityOfElementLocated(stateText)).sendKeys(state);
        return this;
    }

    public P03_RegisterAccountInformationPage enterCity(String city) {
        shortWait(driver).until(ExpectedConditions.visibilityOfElementLocated(cityText)).sendKeys(city);
        return this;
    }

    public P03_RegisterAccountInformationPage enterZipCode(String zip) {
        shortWait(driver).until(ExpectedConditions.visibilityOfElementLocated(zipCodeText)).sendKeys(zip);
        return this;
    }

    public P03_RegisterAccountInformationPage enterMobileNumber(String number) {
        shortWait(driver).until(ExpectedConditions.visibilityOfElementLocated(mobileNumberText)).sendKeys(number);
        return this;
    }

    public P03_RegisterAccountInformationPage clickCheckBox() {
        shortWait(driver).until(ExpectedConditions.elementToBeClickable(checkBoxSelect)).click();
        return this;
    }

    public P03_RegisterAccountInformationPage selectDay(int dayIndex) {
        WebElement dayDropdown = driver.findElement(daySelect);
        new Select(dayDropdown).selectByIndex(dayIndex);
        return this;
    }

    public P03_RegisterAccountInformationPage selectRandomMonth() {
        WebElement monthDropdown = driver.findElement(monthSelect);
        Select select = new Select(monthDropdown);
        List<WebElement> months = select.getOptions();
        if (months.size() > 1) {
            int randomIndex = new Random().nextInt(months.size() - 1) + 1;
            select.selectByIndex(randomIndex);
        }
        return this;
    }

    public P03_RegisterAccountInformationPage selectRandomYear() {
        WebElement yearDropdown = driver.findElement(yearSelect);
        Select select = new Select(yearDropdown);
        List<WebElement> options = select.getOptions();
        List<String> validYears = new ArrayList<>();

        for (WebElement option : options) {
            String yearText = option.getText().trim();
            try {
                int year = Integer.parseInt(yearText);
                if (year >= 1900 && year <= 2021) {
                    validYears.add(yearText);
                }
            } catch (NumberFormatException ignored) {
            }
        }

        if (!validYears.isEmpty()) {
            String selectedYear = validYears.get(new Random().nextInt(validYears.size()));
            select.selectByVisibleText(selectedYear);
        }

        return this;
    }

    public P03_RegisterAccountInformationPage clickCreateAccount() {
        shortWait(driver).until(ExpectedConditions.elementToBeClickable(createAccountButton)).click();
        return this;
    }

    public String getAccountInformationTitleText() {
        return shortWait(driver).until(ExpectedConditions.visibilityOfElementLocated(accountInformationTitleText)).getText();
    }
}
