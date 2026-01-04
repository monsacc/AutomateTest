package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

public class LogoutTest extends BaseTest {
    @Test
    public void testLogout() {
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        loginPage.login("Admin", "admin123");
        dashboardPage.logout();

        Assert.assertTrue(driver.getCurrentUrl().contains("login"), "Logout Failed");
    }
}
