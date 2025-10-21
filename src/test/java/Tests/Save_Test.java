package Tests;

import Data.Pin_Data;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

import static Tests.BaseTest.appData;

public class Save_Test extends BaseTest {

    @Test
    @Description("Negative to save object")
    public void loginWithIncorrectPassword() throws InterruptedException {

        appData.enterUserEmail("Shaqarashvili25@gmail.com");
        appData.ClickContinueButton();
        Thread.sleep(3000);
        appData.enterUserPassword("Asergh.25");
        appData.ClickLoginButton();
        Thread.sleep(10000);

        // Page object ინიციალიზაცია driver-ით
        Pin_Data pinData = new Pin_Data(driver);

        // Profile-ზე დაკლიკება
        pinData.clickProfileButton();

        // Save button-ზე დაკლიკება
        pinData.clickSaveButton();

        // შემოწმება, რომ Profile button ჩანს
        Assert.assertTrue(pinData.ProfileButton.isDisplayed(), "Profile text is visible on the screen");
    }
}
