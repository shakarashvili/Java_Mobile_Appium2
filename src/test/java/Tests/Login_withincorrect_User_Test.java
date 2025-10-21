package Tests;

import Data.Login_withincorrect_User_Data;
import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Login_withincorrect_User_Test extends BaseTest {
    Login_withincorrect_User_Data loginData = new Login_withincorrect_User_Data();

    @Test
    @Description("Negative login test with incorrect password")
    public void loginWithIncorrectPassword() throws InterruptedException {

        appData.enterUserEmail("Shaqarashvili25@gmail.com");
        appData.ClickContinueButton();
        Thread.sleep(3000);
        appData.enterUserPassword("WrongPassword123");
        appData.ClickLoginButton();
        Thread.sleep(5000);
        Assert.assertTrue(loginData.helperText.isDisplayed());
        System.out.println(" error message ins vissible ");
        //Assert.assertTrue(appData.ErrorMessage.isDisplayed(), "ERROR: No error message displayed for wrong password!");
    }
}
