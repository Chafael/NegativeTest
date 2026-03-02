package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas Negativas - demoblaze.com
 *
 * Prueba 1 - Manejo de alertas: Agregar producto inexistente
 * Prueba 2 - Validacion de ausencia: Formulario de contacto vacio
 * Prueba 3 - Sin datos en carrito: Eliminar todos los productos y verificar
 * estado vacio
 * Prueba 4 - Sin accion previa: Verificar que no hay alerta sin clic en Add to
 * cart
 */
public class NegativeTests extends BaseTest {

    private static final String BASE_URL = "https://www.demoblaze.com";
    private static final int WAIT_SECS = 10;

    // ============================================================
    // PRUEBA 1: Manejo de alertas - producto inexistente
    // ============================================================
    @Test
    @DisplayName("Prueba 1 - Manejo de alertas: Agregar producto inexistente")
    public void testAgregarProductoInexistente() {
        String TEST = "Prueba1_ProductoInexistente";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_SECS));

        log(TEST, "Iniciando prueba: Intentar agregar un producto con ID inexistente (9999)");

        // Navegar a un ID de producto que no existe en la tienda
        driver.get(BASE_URL + "/prod.html?idp_=9999");
        log(TEST, "Navegando a URL de producto inexistente: " + driver.getCurrentUrl());

        // Esperar que la pagina cargue
        try {
            Thread.sleep(2500);
        } catch (InterruptedException ignored) {
        }
        takeScreenshot(TEST, "01_pagina_cargada");

        // Verificar el nombre del producto mostrado
        // demoblaze muestra "undefined" cuando el ID no existe en la base de datos
        String nombre = "";
        try {
            nombre = driver.findElement(By.className("name")).getText();
            log(TEST, "Texto en campo nombre del producto: '" + nombre + "'");
        } catch (org.openqa.selenium.NoSuchElementException e) {
            log(TEST, "Elemento de nombre de producto no encontrado en el DOM");
        }

        boolean nombreIndicaInexistente = nombre.isEmpty() || nombre.equalsIgnoreCase("undefined");
        log(TEST, "Nombre indica producto inexistente: " + nombreIndicaInexistente + " (valor='" + nombre + "')");

        // Aunque el template carga, intentar Add to cart para capturar la alerta del
        // sistema
        boolean alertaManejada = false;
        try {
            WebElement addBtn = driver.findElement(By.cssSelector("a.btn-success"));
            if (addBtn.isDisplayed()) {
                log(TEST, "Boton 'Add to cart' presente — haciendo clic para verificar manejo de alerta");
                takeScreenshot(TEST, "02_antes_de_clic");
                addBtn.click();
                try {
                    Alert alert = new WebDriverWait(driver, Duration.ofSeconds(5))
                            .until(ExpectedConditions.alertIsPresent());
                    String alertMsg = alert.getText();
                    alertaManejada = true;
                    log(TEST, "Alerta detectada al intentar agregar producto invalido: '" + alertMsg + "'");
                    alert.accept();
                } catch (Exception ex) {
                    log(TEST, "No aparecio alerta tras clic — el sistema proceso silenciosamente el producto invalido");
                }
            }
        } catch (org.openqa.selenium.NoSuchElementException e) {
            log(TEST, "Boton 'Add to cart' NO encontrado — producto correctamente no disponible");
            nombreIndicaInexistente = true;
        }

        takeScreenshot(TEST, "03_resultado_final");

        // La prueba negativa pasa si:
        // 1) El nombre muestra "undefined" o vacio (producto no existe en BD), O
        // 2) El sistema genero una alerta al intentar agregar un producto invalido
        boolean resultadoEsperado = nombreIndicaInexistente || alertaManejada;
        log(TEST, "Resultado prueba negativa (nombre invalido O alerta generada): " + resultadoEsperado);

        assertTrue(resultadoEsperado,
                "Se esperaba que el sistema mostrara 'undefined' o generara alerta para producto inexistente");
    }

    // ============================================================
    // PRUEBA 2: Validacion de ausencia - formulario de contacto vacio
    // ============================================================
    @Test
    @DisplayName("Prueba 2 - Validacion de ausencia: Formulario de contacto vacio")
    public void testFormularioContactoVacio() {
        String TEST = "Prueba2_ContactoVacio";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_SECS));

        log(TEST, "Iniciando prueba: Enviar formulario de contacto sin datos");

        driver.get(BASE_URL);
        log(TEST, "Pagina principal cargada");
        takeScreenshot(TEST, "01_pagina_principal");

        // Abrir modal de contacto
        WebElement contactLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.linkText("Contact")));
        contactLink.click();
        log(TEST, "Clic en 'Contact' — modal abierto");

        // Esperar que el modal sea visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("exampleModal")));
        takeScreenshot(TEST, "02_modal_abierto");

        // Dejar todos los campos vacios y enviar
        WebElement sendBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[text()='Send message']")));
        sendBtn.click();
        log(TEST, "Clic en 'Send message' con formulario vacio");

        // Esperar posible alert del navegador
        boolean alertaPresente = false;
        String mensajeAlerta = "";
        try {
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            mensajeAlerta = alert.getText();
            alertaPresente = true;
            log(TEST, "Alerta del navegador detectada. Mensaje: " + mensajeAlerta);
            alert.accept();
        } catch (Exception e) {
            log(TEST, "No aparecio alerta del navegador al enviar formulario vacio");
        }

        takeScreenshot(TEST, "03_resultado_envio");

        // Verificar que el modal aun esta visible O aparecio una alerta
        boolean modalAunVisible = false;
        try {
            modalAunVisible = driver.findElement(By.id("exampleModal")).isDisplayed();
        } catch (org.openqa.selenium.NoSuchElementException ignored) {
        }

        log(TEST, "Modal visible despues del envio vacio: " + modalAunVisible);
        log(TEST, "Alerta presente: " + alertaPresente + " | Mensaje: " + mensajeAlerta);

        assertTrue(alertaPresente || modalAunVisible,
                "Se esperaba que el formulario vacio generara una alerta o no cerrara el modal");
    }

    // ============================================================
    // PRUEBA 3: Verificar comportamiento sin datos - carrito
    // ============================================================
    @Test
    @DisplayName("Prueba 3 - Sin datos: Intentar eliminar producto que no esta en carrito")
    public void testEliminarProductoNoEnCarrito() {
        String TEST = "Prueba3_CarritoVacio";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_SECS));

        log(TEST, "Iniciando prueba: Navegar al carrito y verificar comportamiento con carrito vacio");

        driver.get(BASE_URL + "/cart.html");
        log(TEST, "Navegando al carrito: " + driver.getCurrentUrl());

        // Esperar que la tabla del carrito cargue
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("tbodyid")));
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ignored) {
        }
        takeScreenshot(TEST, "01_carrito_inicial");

        List<WebElement> filasIniciales = driver.findElements(By.cssSelector("#tbodyid tr"));
        log(TEST, "Filas en el carrito al inicio de la prueba: " + filasIniciales.size());

        // Eliminar TODOS los items existentes hasta limpiar el carrito
        int intentos = 0;
        while (intentos < 20) {
            List<WebElement> botonesEliminar = driver.findElements(By.xpath("//a[text()='Delete']"));
            if (botonesEliminar.isEmpty()) {
                log(TEST, "No quedan botones 'Delete' — carrito ha quedado vacio");
                break;
            }
            botonesEliminar.get(0).click();
            log(TEST, "Eliminando item del carrito, intento #" + (intentos + 1));
            try {
                Thread.sleep(1500);
            } catch (InterruptedException ignored) {
            }
            intentos++;
        }

        // Verificar que no quedan botones de eliminar (carrito vacio)
        List<WebElement> botonesRestantes = driver.findElements(By.xpath("//a[text()='Delete']"));
        log(TEST, "Botones 'Delete' en carrito vacio: " + botonesRestantes.size());

        if (botonesRestantes.isEmpty()) {
            log(TEST, "CORRECTO: No hay botones 'Delete' cuando el carrito esta vacio");
        } else {
            log(TEST, "ADVERTENCIA: Aun quedan botones de eliminar");
        }

        takeScreenshot(TEST, "02_resultado_carrito_vacio");

        List<WebElement> filasFinales = driver.findElements(By.cssSelector("#tbodyid tr"));
        log(TEST, "Filas en el carrito al final: " + filasFinales.size());

        assertEquals(0, botonesRestantes.size(),
                "Se esperaba carrito vacio sin botones Delete, pero se encontraron " + botonesRestantes.size());
    }

    // ============================================================
    // PRUEBA 4: Sin accion previa - no debe aparecer alerta sin clic en Add to cart
    // ============================================================
    @Test
    @DisplayName("Prueba 4 - Sin accion: No debe haber alerta sin clic en Add to cart")
    public void testAlertaSinClickAddToCart() {
        String TEST = "Prueba4_SinAlerta";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_SECS));

        log(TEST, "Iniciando prueba: Ingresar a pagina de producto SIN hacer clic en Add to cart");

        // Navegar a un producto real (Samsung galaxy s6 = id 1)
        driver.get(BASE_URL + "/prod.html?idp_=1");
        log(TEST, "Producto cargado: " + driver.getCurrentUrl());

        // Esperar que el titulo del producto sea visible (tag h2 con clase "name")
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("name")));
        takeScreenshot(TEST, "01_pagina_producto");

        String nombreProducto = driver.findElement(By.className("name")).getText();
        log(TEST, "Producto visible: " + nombreProducto);
        log(TEST, "NO se hace clic en 'Add to cart' — verificando ausencia de alerta");

        // Intentar capturar cualquier alerta presente sin haber hecho clic
        boolean alertaInesperada = false;
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            String msg = alert.getText();
            alertaInesperada = true;
            log(TEST, "Alerta inesperada detectada sin ninguna accion! Mensaje: " + msg);
            alert.accept();
        } catch (Exception e) {
            log(TEST, "Correcto: ninguna alerta aparecio sin haber hecho clic en 'Add to cart'");
        }

        takeScreenshot(TEST, "02_sin_alerta_confirmado");

        assertFalse(alertaInesperada,
                "Se detecto una alerta sin haber realizado ninguna accion — comportamiento inesperado");
    }
}
