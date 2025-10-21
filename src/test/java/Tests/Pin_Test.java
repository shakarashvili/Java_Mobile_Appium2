package Tests;
import Data.Login_withincorrect_User_Data;
import Data.Pin_Data;
import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import static Tests.BaseTest.appData;

public class Pin_Test extends  BaseTest{

    //Login_withincorrect_User_Data loginData = new Login_withincorrect_User_Data();
    Pin_Data PinData = new Pin_Data(driver);

    @Test
    @Description("Negative login test with incorrect password")
    public void loginWithIncorrectPassword() throws InterruptedException {

        appData.enterUserEmail("Shaqarashvili25@gmail.com");
        appData.ClickContinueButton();
        Thread.sleep(3000);
        appData.enterUserPassword("Asergh.25");
        appData.ClickLoginButton();
        Thread.sleep(6000);
        PinData.tapAtCoordinates(200, 1300);


        appData.ProfilePage.click();

        //Assert.assertTrue(appData.ErrorMessage.isDisplayed(), "ERROR: No error message displayed for wrong password!");
    }
}
