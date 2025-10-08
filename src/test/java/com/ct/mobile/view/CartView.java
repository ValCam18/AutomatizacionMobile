package com.ct.mobile.view;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartView {

    private final AppiumDriver driver;
    private final WebDriverWait wait;

    public CartView(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void addToCart(int unidades) {
        //By plusButton = MobileBy.AccessibilityId("Increase item quantity");
        //By addCartButton = MobileBy.AccessibilityId("Add to Cart");
        By plusButton = By.id("com.saucelabs.mydemoapp.android:id/plusIV");
        By addCartButton = By.id("com.saucelabs.mydemoapp.android:id/cartBt");

        // Scroll hasta que el botón + sea visible
        while (driver.findElements(plusButton).isEmpty()) {
            int width = driver.manage().window().getSize().width;
            int height = driver.manage().window().getSize().height;

            new TouchAction((PerformsTouchActions) driver)
                    .press(PointOption.point(width / 2, (int) (height * 0.8)))
                    .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
                    .moveTo(PointOption.point(width / 2, (int) (height * 0.2)))
                    .release()
                    .perform();
        }

        // Espera y clic en +
        WebElement plusBtn = wait.until(ExpectedConditions.elementToBeClickable(plusButton));
        for (int i = 1; i < unidades; i++) { // 1 ya viene seleccionado
            plusBtn.click();
        }

        // Espera y clic en Add to Cart
        WebElement addCartBtn = wait.until(ExpectedConditions.elementToBeClickable(addCartButton));
        addCartBtn.click();
    }

    public boolean cartIsUpdated() {
        By cartCounter = MobileBy.id("com.saucelabs.mydemoapp.android:id/cartTV");
        WebElement contador = wait.until(ExpectedConditions.visibilityOfElementLocated(cartCounter));
        try {
            return Integer.parseInt(contador.getText()) > 0;
        } catch (Exception e) {
            return false;
        }
    }
}
