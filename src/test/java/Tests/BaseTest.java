package Tests;

import Data.Login_User_Data;
import Data.Login_withincorrect_User_Data;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {
    protected static AndroidDriver driver;
    protected static Login_User_Data appData;
    protected static WebDriverWait wait;

    @BeforeTest
    public void setUp() throws MalformedURLException {
        System.out.println("Initializing Appium driver...");
        DesiredCapabilities cap = new DesiredCapabilities();
        cap.setCapability("appium:automationName", "UiAutomator2");
        cap.setCapability("appium:udid", "emulator-5554");
        cap.setCapability("appium:appPackage", "com.pinterest");
        cap.setCapability("appium:appActivity", "com.pinterest.SplashActivity");
        cap.setCapability("appium:skipUnlock", true);
        cap.setCapability("appium:noReset", true);
        cap.setCapability("appium:autoGrantPermissions", true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), cap);
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        appData = new Login_User_Data(driver);


        System.out.println("Appium driver initialized.");
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            System.out.println("Closing Appium driver...");
            driver.quit();
            System.out.println("Appium driver closed.");
        }
    }
}
