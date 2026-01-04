package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AdminPage {
    WebDriver driver;
    WebDriverWait wait;

    By adminMenu = By.xpath("//span[text()='Admin']");
    By userNameField = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
    By searchButton = By.xpath("//button[@type='submit']");
    By firstResultUser = By.xpath("(//div[@role='cell'])[2]");

    public AdminPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickAdmin() {
        wait.until(ExpectedConditions.elementToBeClickable(adminMenu)).click();
    }

    public void searchByUser(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(userNameField)).sendKeys(username);
        driver.findElement(searchButton).click();
    }

    public String getFirstResult() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstResultUser)).getText();
    }
}
