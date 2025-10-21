package Tests;

import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Login_User_Test extends BaseTest {

    @Test
    @Description("Positive login test with correct credentials")
    public void loginTest() throws InterruptedException {
        appData.enterUserEmail("Shaqarashvili25@gmail.com");
        appData.ClickContinueButton();
        Thread.sleep(3000);
        appData.enterUserPassword("Asergh.25");
        appData.ClickLoginButton();
        Thread.sleep(6000);
        Assert.assertTrue(appData.Foryou.isDisplayed(), "ERROR: The 'Foryou' icon is not displayed!");
        appData.LogOut();
    }
}
