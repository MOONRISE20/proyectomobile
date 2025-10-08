package com.ct.mobile.view;

import com.ct.mobile.config.MobileDriverManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartView {

    private final AppiumDriver driver;
    private WebDriverWait wait;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your Cart']")
    private WebElement cartTitle;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='test-Item']")
    private List<WebElement> cartItems;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='test-REMOVE']")
    private List<WebElement> removeButtons;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='test-Cart']/android.view.ViewGroup/android.widget.ImageView")
    private WebElement backButton;

    public CartView() {
        this(MobileDriverManager.getDriver());
    }

    public CartView(AppiumDriver driver) {
        if (driver == null) {
            throw new IllegalStateException("El AppiumDriver es null. Verifica que esté inicializado antes de usar CartView.");
        }
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    public boolean showCartView() {
        try {
            wait.until(ExpectedConditions.visibilityOf(cartTitle));
            return cartTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Criterio 3: Validar carrito
    public int getCartItemCount() {
        try {
            wait.until(ExpectedConditions.visibilityOf(cartTitle));
            Thread.sleep(500);
            return cartItems.size();
        } catch (Exception e) {
            System.out.println("Error al obtener cantidad de artículos: " + e.getMessage());
            return 0;
        }
    }

    public void clearCart() {
        try {
            while (!removeButtons.isEmpty()) {
                wait.until(ExpectedConditions.elementToBeClickable(removeButtons.get(0)));
                removeButtons.get(0).click();
                Thread.sleep(300);
                PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
            }
            System.out.println("Carrito limpiado");
        } catch (Exception e) {
            System.out.println("Carrito vacío o error al limpiar: " + e.getMessage());
        }
    }

    public void goBack() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(backButton));
            backButton.click();
            Thread.sleep(500);
        } catch (Exception e) {
            throw new RuntimeException("Error al regresar del carrito: " + e.getMessage());
        }
    }
}