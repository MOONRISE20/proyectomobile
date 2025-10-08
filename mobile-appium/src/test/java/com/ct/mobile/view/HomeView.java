package com.ct.mobile.view;

import com.ct.mobile.config.MobileDriverManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomeView {

    private final AppiumDriver driver;
    private WebDriverWait wait;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Products']")
    private WebElement productsTitle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text]")
    private List<WebElement> productTitles;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='test-Cart']/android.view.ViewGroup/android.widget.ImageView")
    private WebElement cartIcon;

    public HomeView() {
        this(MobileDriverManager.getDriver());
    }

    public HomeView(AppiumDriver driver) {
        if (driver == null) {
            throw new IllegalStateException("El AppiumDriver es null. Verifica que esté inicializado antes de usar HomeView.");
        }
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    public static By selectProductLocator(String productName) {
        return AppiumBy.xpath("//android.widget.TextView[@text='" + productName + "']");
    }

    public boolean showProductsScreen() {
        try {
            wait.until(ExpectedConditions.visibilityOf(productsTitle));
            return productsTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void selectProduct(String productName) {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(productTitles));

            for (WebElement product : productTitles) {
                if (product.getText().equalsIgnoreCase(productName)) {
                    wait.until(ExpectedConditions.elementToBeClickable(product));
                    product.click();
                    return;
                }
            }
            throw new RuntimeException("Producto no encontrado: " + productName);
        } catch (Exception e) {
            throw new RuntimeException("Error al seleccionar producto: " + e.getMessage());
        }
    }

    public void openCart() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(cartIcon));
            cartIcon.click();
        } catch (Exception e) {
            throw new RuntimeException("Error al abrir carrito: " + e.getMessage());
        }
    }
}