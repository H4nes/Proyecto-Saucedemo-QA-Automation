package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SaucePage {
    // Instancia del WebDriver para interactuar con el navegador
    WebDriver driver;

    // Localizadores de elementos en la página de SauceDemo
    By userField = By.id("user-name"); // Campo de entrada para el nombre de usuario
    By passField = By.id("password"); // Campo de entrada para la contraseña
    By loginBtn  = By.id("login-button"); // Botón para iniciar sesión
    By productBtn = By.id("add-to-cart-sauce-labs-backpack"); // Botón para agregar la mochila al carrito
    By cartIcon = By.className("shopping_cart_badge"); // Icono del carrito que muestra el número de items
    By removeBackpackBtn = By.id("remove-sauce-labs-backpack"); // Botón para remover la mochila del carrito

    // Constructor que recibe el WebDriver
    public SaucePage(WebDriver driver) {
        this.driver = driver;
    }

    // Método para realizar el login en la página
    public void login(String user, String pass) {
        // Ingresa el nombre de usuario
        driver.findElement(userField).sendKeys(user);
        // Ingresa la contraseña
        driver.findElement(passField).sendKeys(pass);
        // Hace clic en el botón de login
        driver.findElement(loginBtn).click();
    }

    // Método para agregar un producto al carrito (mochila)
    public void agregarProducto() {
        // Hace clic en el botón para agregar la mochila al carrito
        driver.findElement(productBtn).click();
    }

    // Método para obtener el texto del icono del carrito (número de items)
    public String obtenerTextoCarrito() {
        // Devuelve el texto del badge del carrito
        return driver.findElement(cartIcon).getText();
    }

    // Método para hacer clic en el botón de remover mochila
    public void clickEnRemoverMochila() {
        // Hace clic en el botón para remover la mochila del carrito
        driver.findElement(removeBackpackBtn).click();
    }

    // Método para verificar si el carrito está vacío
    public boolean carritoEstaVacio() {
        // Verifica si el elemento del badge del carrito no existe (carrito vacío)
        return driver.findElements(By.className("shopping_cart_badge")).isEmpty();
    }

    // Localizador para el filtro de precios
    By filtroPrecios = By.cssSelector("*[data-test=\"product-sort-container\"]");

    // Método para seleccionar el filtro de precios
    public void seleccionarFiltroPrecio() {
        // Hace clic en el dropdown del filtro de precios
        driver.findElement(filtroPrecios).click();
    }

}