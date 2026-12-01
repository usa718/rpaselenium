package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class RPAChallengePage {

    WebDriver driver;

    public RPAChallengePage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators

    private By startButton =
            By.xpath("//button[contains(text(),'Start')]");

    private By firstName =
            By.xpath("//input[@ng-reflect-name='labelFirstName']");

    private By lastName =
            By.xpath("//input[@ng-reflect-name='labelLastName']");

    private By companyName =
            By.xpath("//input[@ng-reflect-name='labelCompanyName']");

    private By roleInCompany =
            By.xpath("//input[@ng-reflect-name='labelRole']");

    private By address =
            By.xpath("//input[@ng-reflect-name='labelAddress']");

    private By email =
            By.xpath("//input[@ng-reflect-name='labelEmail']");

    private By phoneNumber =
            By.xpath("//input[@ng-reflect-name='labelPhone']");

    private By submitButton =
            By.xpath("//input[@type='submit']");

    // Methods

    public void clickStartButton() {
        driver.findElement(startButton).click();
    }

    public void enterFirstName(String value) {
        driver.findElement(firstName).sendKeys(value);
    }

    public void enterLastName(String value) {
        driver.findElement(lastName).sendKeys(value);
    }

    public void enterCompanyName(String value) {
        driver.findElement(companyName).sendKeys(value);
    }

    public void enterRoleInCompany(String value) {
        driver.findElement(roleInCompany).sendKeys(value);
    }

    public void enterAddress(String value) {
        driver.findElement(address).sendKeys(value);
    }

    public void enterEmail(String value) {
        driver.findElement(email).sendKeys(value);
    }

    public void enterPhoneNumber(String value) {
        driver.findElement(phoneNumber).sendKeys(value);
    }

    public void clickSubmitButton() {
        driver.findElement(submitButton).click();
    }

}