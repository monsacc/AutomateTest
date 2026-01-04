package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PIMPage {
    WebDriver driver;
    WebDriverWait wait;

    By pimMenu = By.xpath("//span[text()='PIM']");
    By addButton = By.xpath("//button[contains(.,'Add')]");
    By firstNameField = By.name("firstName");
    By lastNameField = By.name("lastName");
    By saveButton = By.xpath("//button[contains(.,'Save')]");
    By successToast = By.xpath("//p[contains(@class,'oxd-text--toast-title')]");
    By firstNameError = By.xpath("//label[text()='Employee Full Name']/parent::div/following-sibling::div//span[contains(@class,'oxd-input-group__message')]");

    public PIMPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    }

    public void clickPIM() {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
    }

    public void clickAdd() {
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public void addEmployee(String fName, String lName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(fName);
        driver.findElement(lastNameField).sendKeys(lName);
        driver.findElement(saveButton).click();
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successToast)).getText();
    }

    public String getFirstNameErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameError)).getText();
    }
}
