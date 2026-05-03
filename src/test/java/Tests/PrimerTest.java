package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class PrimerTest extends BaseTest{

    // Prueba para verificar que se puede agregar una mochila al carrito
    @Test
    public void probarAgregarMochila() {
        // Agrega el producto al carrito usando el método de la página
        sauce.agregarProducto();
        // Verifica que el texto del carrito sea "1" (un producto agregado)
        Assert.assertEquals(sauce.obtenerTextoCarrito(), "1");
        // Imprime un mensaje de éxito en la consola
        System.out.println("¡Prueba exitosa! El producto está en el carrito.");
    }

    // Prueba para validar que el usuario puede quitar un producto del carrito
    @Test(description = "Validar que el usuario puede quitar un producto del carrito")
    public void probarQuitarProducto() {
        // Agrega el producto al carrito
        sauce.agregarProducto();
        // Remueve el producto del carrito
        sauce.clickEnRemoverMochila();
        // Verifica que el carrito esté vacío
        Assert.assertTrue(sauce.carritoEstaVacio(), "Error: El producto sigue en el carrito");
        // Imprime un mensaje de éxito en la consola
        System.out.println("¡Prueba exitosa! El producto fue removido correctamente.");
    }

    // Prueba para validar el funcionamiento del filtro de orden de precios
    @Test(description = "Validar el funcionamiento del filtro de orden de precios")
    public void probarOrdenDePrecios() {
        // El login ya se ejecutó en el BeforeMethod de BaseTest

        // Ejecuta la acción de seleccionar el filtro de precios
        sauce.seleccionarFiltroPrecio();

        // (Opcional) Puedes agregar una validación aquí si es necesario
        System.out.println("¡Prueba de filtro ejecutada correctamente!");
    }


}