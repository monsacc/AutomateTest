package tests;


import data.PIMData;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PIMPage;

public class PIMTest extends BaseTest {
    LoginPage loginPage;
    PIMPage pimPage;

    @BeforeMethod
    public void setupPIMTest() {
        loginPage = new LoginPage(driver);
        pimPage = new PIMPage(driver);
        loginPage.login("Admin", "admin123");
        pimPage.clickPIM();
    }

    @Test(dataProvider = "pimTestData", dataProviderClass = PIMData.class)
    public void testAddMultiEmployee(String firstName, String lastName) {
        pimPage.clickAdd();
        pimPage.addEmployee(firstName, lastName);
        String expectResult = "Success";
        String actualResult = pimPage.getSuccessMessage();
        Assert.assertEquals(actualResult, expectResult, "should have success msg");
    }


    @Test
    public void addEmployeeWithoutFirstName() {
        pimPage.clickAdd();
        pimPage.addEmployee("", "wite");
        String expectResult = "Required";
        String actualResult = pimPage.getFirstNameErrorMessage();
        Assert.assertEquals(actualResult, expectResult, "Do not have firstname error message");
    }

}
