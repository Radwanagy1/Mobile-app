import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class Positive extends SetUp {
    @Test
    public void S1() {
        Appium.findElement(AppiumBy.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[3]/android.widget.Button")).click();
        Appium.findElement(AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[1]")).sendKeys("Radwa");
        Appium.findElement(AppiumBy.xpath("//android.widget.ScrollView/android.widget.EditText[2]")).sendKeys("Bounce One");
        Appium.findElement(AppiumBy.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[2]/android.widget.Button")).click();
    }
    @Test
    public void S2(){
        Appium.findElement(AppiumBy.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[1]/android.view.View[2]")).click();
        Appium.findElement(AppiumBy.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[2]/android.widget.Button")).click();
        Appium.findElement(AppiumBy.xpath("//android.widget.EditText[@text=\"Radwa\"]")).sendKeys("One");
        Appium.findElement(AppiumBy.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[2]/android.widget.Button")).click();
    }

    @Test
    public void B1() {
        for (int i = 0; i <= 55; i++) {
            S1();
        }
    }

    @Test
    public void S4() {
        Appium.findElement(AppiumBy.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[1]/android.view.View[1]/android.widget.CheckBox")).click();
    }

    @Test
    public void S5() {
        Appium.findElement(AppiumBy.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[2]/android.view.View[2]/android.widget.Button")).click();
        Appium.findElement(AppiumBy.xpath("//android.widget.TextView[@text=\"Completed\"]")).click();
    }
    @Test
        public void S3(){
            Appium.findElement(AppiumBy.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[1]/android.view.View[1]")).click();
            Appium.findElement(AppiumBy.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[1]/android.view.View[2]/android.widget.Button")).click();
        }



}


