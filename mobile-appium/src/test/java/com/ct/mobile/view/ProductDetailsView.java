package com.ct.mobile.view;

import com.ct.mobile.config.MobileDriverManager;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailsView {

    private final AppiumDriver driver;
    private WebDriverWait wait;

    public ProductDetailsView() {
        this(MobileDriverManager.getDriver());
    }

    public ProductDetailsView(AppiumDriver driver) {
        if (driver == null) {
            throw new IllegalStateException("El AppiumDriver es null");
        }
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // 30 segundos
    }

    public void addToCart() {
        try {
            Thread.sleep(3000); // 3 segundos de espera inicial

            By addToCartLocator = By.id("com.saucelabs.mydemoapp.android:id/cartBt");

            // Esperar hasta 30 segundos a que el elemento esté presente
            WebElement addButton = wait.until(ExpectedConditions.presenceOfElementLocated(addToCartLocator));
            System.out.println("Botón encontrado");

            Thread.sleep(1000);

            // Esperar hasta 30 segundos a que sea clickeable
            wait.until(ExpectedConditions.elementToBeClickable(addToCartLocator));
            System.out.println("Botón clickeable");

            addButton.click();
            Thread.sleep(2000);
            System.out.println("Producto agregado al carrito");
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            throw new RuntimeException("Error al agregar al carrito: " + e.getMessage());
        }
    }

    public void goBack() {
        try {
            driver.navigate().back();
            Thread.sleep(1500);
        } catch (Exception e) {
            throw new RuntimeException("Error al regresar: " + e.getMessage());
        }
    }
}
