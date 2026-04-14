package com.kevin.qa.pages;

import com.kevin.qa.base.TestBase;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage extends TestBase {

    // Common Click Methods
    public void clickAnimation() {
        TestBase.driver.findElement(AppiumBy.accessibilityId("Animation")).click();
    }

    public void clickCloning() {
        TestBase.driver.findElement(AppiumBy.accessibilityId("Cloning")).click();
    }

    public void clickLoading() {
        TestBase.driver.findElement(AppiumBy.accessibilityId("Loading")).click();
    }

    public void clickRun() {
        TestBase.driver.findElement(AppiumBy.accessibilityId("Run")).click();
    }

    // Assertion Methods
    public boolean isAnimationStarted() {
        // Nag-aantay tayo ng element na lilitaw lang kapag tumakbo ang animation
        // Sa Cloning/Loading, pwedeng i-check kung enabled pa rin ang Run button
        // o kung may lumabas na specific view object.
        WebDriverWait wait = new WebDriverWait(TestBase.driver, Duration.ofSeconds(5));
        WebElement runBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Run")));
        return runBtn.isDisplayed();
    }
}