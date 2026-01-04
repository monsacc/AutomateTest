package data;

import org.testng.annotations.DataProvider;

public class LoginData {
    @DataProvider(name = "loginTestData")
    public Object[][] loginData(){
        return new Object[][] {
                {"Admin", "admin123", "success"},
                {"Admin", "wrong123", "fail"},
                {"WrongUser", "admin123", "fail"},
                {"", "asdf", "empty"}
        };
    }
}
