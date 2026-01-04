package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AdminPage;
import pages.LoginPage;

public class AdminTest extends BaseTest {
    LoginPage loginPage;
    AdminPage adminPage;


    @BeforeMethod
    public void setupAdminTest() {
        loginPage = new LoginPage(driver);
        adminPage = new AdminPage(driver);
        loginPage.login("Admin", "admin123");
        adminPage.clickAdmin();

    }

    @Test
    public void testSearchByUser() {
        String username = "Admin";
        adminPage.searchByUser(username);
        String actualResult = adminPage.getFirstResult();
        Assert.assertEquals(actualResult, username, "search not found");
    }

    @Test
    public void testSearchNonExistUser() {
        String username = "notuser";
        adminPage.searchByUser(username);
        By noRecordMsg = By.xpath("//span[text()='No Records Found']");
        boolean isDisplayed = driver.findElement(noRecordMsg).isDisplayed();
        Assert.assertTrue(isDisplayed, "Msg 'No Records Found' should displayed");
    }


}
