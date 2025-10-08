package com.ct.mobile.step;

import com.ct.mobile.config.MobileDriverManager;
import com.ct.mobile.view.CartView;
import com.ct.mobile.view.HomeView;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import io.appium.java_client.MobileBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.AndroidDriver;



public class CartStep {

    private final AppiumDriver driver;
    private final HomeView homeView;
    private final CartView cartView;

    public CartStep() {
        this.driver = MobileDriverManager.getDriver();
        if (driver == null) throw new IllegalStateException("Driver no inicializado.");
        this.homeView = new HomeView(driver);
        this.cartView = new CartView(driver);
    }

    public void openHome() {
        if (!homeView.showMainView()) {
            throw new AssertionError("Pantalla principal de productos no visible");
        }
    }

    public void validateProductsLoaded() {
        // Solo validamos que el primer producto esté visible
        if (!driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/productTV")).isDisplayed()) {
            throw new AssertionError("Productos no cargaron correctamente");
        }
    }

    public void addProductToCart(String producto, int unidades) {
        // Dar clic sobre el producto en la galería
        By productLocator = homeView.product(producto);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(productLocator))
                .click();

        // Esperar a que cargue la pantalla de detalle
        By plusButton = MobileBy.AccessibilityId("Increase item quantity");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(plusButton));

        // Agregar unidades al carrito
        cartView.addToCart(unidades);

    }


    public void validateCartUpdated() {
        if (!cartView.cartIsUpdated()) {
            throw new AssertionError("Carrito no se actualizó correctamente");
        }
        ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.BACK));
    }
}
