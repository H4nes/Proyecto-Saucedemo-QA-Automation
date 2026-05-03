package Tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import Pages.SaucePage;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseTest {
    // Declaración de variables protegidas para que las clases hijas puedan acceder
    protected WebDriver driver; // Instancia del navegador web
    protected SaucePage sauce; // Instancia de la página de SauceDemo

    @BeforeMethod
    public void setUp() {
        // Configura automáticamente el ChromeDriver usando WebDriverManager
        WebDriverManager.chromedriver().setup();

        // Configuración para ejecutar Chrome en modo headless (sin interfaz gráfica)
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless"); // Ejecuta el navegador en segundo plano
        options.addArguments("--disable-gpu"); // Desactiva la aceleración GPU para compatibilidad
        options.addArguments("--window-size=1920,1080"); // Define el tamaño de la ventana virtual

        // Inicializa el driver de Chrome con las opciones configuradas
        driver = new ChromeDriver(options);
        // Navega a la página de SauceDemo
        driver.get("https://www.saucedemo.com/");

        // Inicializa la página de SauceDemo y realiza el login
        sauce = new SaucePage(driver);
        sauce.login("standard_user", "secret_sauce");
    }

    @AfterMethod
    public void tearDown() {
        // Cierra el navegador si está abierto
        if (driver != null) {
            driver.quit();
        }
    }
}