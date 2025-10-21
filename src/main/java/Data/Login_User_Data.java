package Data;
import com.google.common.collect.ImmutableMap;
import io.appium.java_client.*;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


import io.appium.java_client.touch.offset.PointOption;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import io.appium.java_client.TouchAction;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.PerformsTouchActions;
import org.testng.Assert;

public class Login_User_Data {
    public static AppiumDriver driver;  // ✅ Instance variable (not static)

    public Login_User_Data(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
}

    // Define Mobile Elements
    @FindBy(id = "com.pinterest:id/edit_text")
    public WebElement EmailAdressLine;

    @FindBy(id = "com.pinterest:id/continue_email_bt")
    public WebElement ContinueButton;

    @FindBy(xpath = "//android.widget.EditText[@resource-id='com.pinterest:id/edit_text' and @text='Enter your password']")
    public WebElement passwordInput;

    @FindBy(id = "com.pinterest:id/login_bt")
    public WebElement LoginButton;

    @FindBy(id = "com.pinterest:id/tab_text")
    public WebElement Foryou;

    @FindBy(id = "com.pinterest:id/profile_user_avatar_component")
    public WebElement ProfilePage2;

    @FindBy(id = "com.pinterest:id/tab_avatar")
    public WebElement ProfilePage;


    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.pinterest:id/settings_menu_item_title\" and @text=\"Log out\"]")
    public WebElement LogOutButton;


    //
    // Actions
    public void enterUserEmail(String Email) {
        EmailAdressLine.sendKeys(Email);
    }

    public void ClickContinueButton(){
        ContinueButton.click();
    }

    public void enterUserPassword(String Password) {
        passwordInput.sendKeys(Password);
    }
    public void ClickLoginButton(){
        LoginButton.click();
    }




    // Steps
    @Step

    public void LogOut(){
        ProfilePage.click();
        ProfilePage2.click();
        LogOutButton.click();
    }
//    public void ProfilePageClick(){
//        ProfilePage.click();
//    }
//
//    public void ProfilePage2Click(){
//        ProfilePage2.click();
//    }
//
//   public void LogOutButtonClick(){
//        LogOutButton.click();
//   }








}
