package com.ct.mobile.hooks;

import com.ct.mobile.config.MobileDriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hook {

    @Before
    public void before(Scenario scenario) {
        System.out.println("Iniciando escenario: " + scenario.getName());

        // Iniciar driver ANTES de cada escenario
        if (MobileDriverManager.getDriver() == null) {
            String platform = System.getProperty("platformName", "Android");
            String serverUrl = System.getProperty("appiumServerUrl", "http://127.0.0.1:4723/");
            MobileDriverManager.startDriver(platform, serverUrl);
        }
    }

    @After
    public void after(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                System.err.println("Escenario fallido: " + scenario.getName());
                byte[] screenshot = ((TakesScreenshot) MobileDriverManager.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "captura_fallo");
                System.out.println("Captura de pantalla guardada");
            } else {
                System.out.println("Escenario exitoso: " + scenario.getName());
            }
        } catch (Exception e) {
            System.err.println("Error en teardown: " + e.getMessage());
        }

        // CERRAR driver DESPUÉS de cada escenario para empezar limpio
        MobileDriverManager.stopDriver();
    }
}
