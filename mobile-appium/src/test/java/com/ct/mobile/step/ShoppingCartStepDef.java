package com.ct.mobile.step;

import com.ct.mobile.config.MobileDriverManager;
import com.ct.mobile.view.CartView;
import com.ct.mobile.view.HomeView;
import com.ct.mobile.view.ProductDetailsView;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class ShoppingCartStepDef {

    private final AppiumDriver driver;
    private HomeView homeView;
    private ProductDetailsView productDetailsView;
    private CartView cartView;

    public ShoppingCartStepDef() {
        this.driver = MobileDriverManager.getDriver();
        if (this.driver == null) {
            throw new IllegalStateException("El driver no ha sido inicializado. Por favor, inicia el driver antes de crear una instancia de ShoppingCartStepDef.");
        }
        this.homeView = new HomeView(driver);
        this.productDetailsView = new ProductDetailsView(driver);
        this.cartView = new CartView(driver);
    }

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaAplicacionDeSauceLabs() {
        // Criterio 1: Validar carga de aplicación (2 puntos)
        boolean visible = homeView.showProductsScreen();
        Assert.assertTrue("La aplicación debería cargarse correctamente", visible);
        System.out.println("Aplicación cargada exitosamente");
    }

    @And("valido que se agreguen correctamente los productos en la galeria")
    public void validoQueSeAgregunCorrectamenteLosProductosEnLaGaleria() {
        boolean galeriaVisible = homeView.showProductsScreen();
        Assert.assertTrue("La galería de productos debe estar visible", galeriaVisible);
        System.out.println("Galería de productos validada correctamente");
    }

    @When("agrego {int} unidades del siguiente producto {string}")
    public void agregoUnidadesDelSiguienteProducto(int unidades, String producto) {
        // Criterio 2: Agregar Producto (4 puntos)
        homeView.selectProduct(producto);
        System.out.println("Producto seleccionado: " + producto);

        for (int i = 0; i < unidades; i++) {
            productDetailsView.addToCart();
            System.out.println("Unidad " + (i + 1) + " de " + unidades + " agregada al carrito");
        }

        productDetailsView.goBack();
    }

    @Then("valido el carrito de compra se actualice correctamente")
    public void validoElCarritoDeCompraSActualiceCorrectamente() {
        // Criterio 3: Validar Agregar Producto (4 puntos)
        homeView.openCart();

        int cantidadItems = cartView.getCartItemCount();
        Assert.assertTrue("El carrito debe contener productos", cantidadItems > 0);

        System.out.println("Carrito actualizado correctamente con " + cantidadItems + " item(s)");

        // Limpiar carrito para el siguiente test
        cartView.clearCart();
        cartView.goBack();
    }
}
