package data;

import org.testng.annotations.DataProvider;

public class PIMData {
    @DataProvider(name = "pimTestData")
    public Object[][] pimData() {
        return new Object[][]{
                {"Somsak", "TechX01"},
                {"Wichai", "TechX02"},
                {"Mana", "TechX03"}
        };
    }
}