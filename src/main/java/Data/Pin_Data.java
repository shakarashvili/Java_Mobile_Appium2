package Data;

import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pin_Data {

    AndroidDriver driver;

    // Constructor
    public Pin_Data(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // Locators
    @FindBy(xpath = "//*[@text='Profile']")
    public WebElement ProfileButton;

    @FindBy(id = "com.pinterest:id/save_pinit_bt")
    public WebElement SavePinitBtn;

    @FindBy(id = "//android.view.View[@content-desc=\"Pin, This may contain: a large bed sitting inside of a bedroom next to tall windows\"]")
    public WebElement ProfilePage;

    // Actions
    public void clickProfileButton() {
        ProfilePage.click();
    }

    public void clickSaveButton() {
        SavePinitBtn.click();
    }

    public void tapAtCoordinates(int x, int y) {
        TouchAction action = new TouchAction((PerformsTouchActions) driver);
        action.tap(PointOption.point(x, y)).perform();
    }
}
