package com.ct.mobile.view;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.MobileBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import io.appium.java_client.MobileBy;
import org.openqa.selenium.By;

import java.time.Duration;

public class HomeView {

    private final AppiumDriver driver;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement productTitle;

    public HomeView(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    public boolean showMainView() {
        try {
            return productTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public By product(String producto) {
        // Devuelve un locator que apunta al ImageView clickeable
        return MobileBy.AccessibilityId(producto);
    }
}
