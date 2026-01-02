import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class SetUp {

    public AppiumDriver Appium;
    public WebDriverWait Wait;

    @BeforeMethod
    public void open() throws MalformedURLException {
        DesiredCapabilities Connection = new DesiredCapabilities();
        Connection.setCapability("platformName", "Android");
        Connection.setCapability("appium:automationName", "UiAutomator2");
        Connection.setCapability("appium:deviceName", "AMABUN4528G16147");
        Connection.setCapability("appium:appPackage", "com.example.android.architecture.blueprints.main");
        Connection.setCapability("appium:appActivity", "com.example.android.architecture.blueprints.todoapp.TodoActivity");
        Connection.setCapability("appium:noReset", true);

        Appium = new AndroidDriver(new URL("http://127.0.0.1:4723/"), Connection);
        Wait = new WebDriverWait(Appium, Duration.ofSeconds(3));
    }

    @AfterMethod
    public void shutdown() {
        if (Appium != null) {
            Appium.quit();
        }
    }
}