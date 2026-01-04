package tests;

import data.LoginData;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    LoginPage loginPage;

    @BeforeMethod
    public void setupLogin() {
        loginPage = new LoginPage(driver);
    }


    @Test(dataProvider = "loginTestData", dataProviderClass = LoginData.class)
    public void testLoginMultiScenario(String username, String password, String expectedResult) {
        loginPage.login(username, password);

        if (expectedResult.equals("success")) {
            Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"), "should stay in dashboard page");
        } else if (expectedResult.equals("fail")) {
            String actualError = loginPage.getErrorMessage();
            Assert.assertEquals(actualError, "Invalid credentials", "\nshould have an error message");
        } else if (expectedResult.equals("empty")) {
            String actualError = loginPage.getRequiredMessage();
            // Wrong Expected Result (this line for test capture)
            Assert.assertEquals(actualError, "Invalid credentials", "should have an error message");
        }
    }


}
