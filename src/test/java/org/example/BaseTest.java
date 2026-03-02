package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase base para todas las pruebas negativas.
 * Gestiona la configuración/cierre del WebDriver,
 * captura de pantallas y escritura de logs por prueba.
 */
public class BaseTest {

    protected WebDriver driver;

    // Directorios de salida (relativos al proyecto)
    private static final String SCREENSHOTS_DIR = "screenshots";
    private static final String LOGS_DIR = "logs";

    private static final DateTimeFormatter TS_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Nombre de la prueba en curso (para nombrar archivos)
    protected String currentTestName = "test";

    // ─────────────────────────────────────────────
    // Configuración antes de cada prueba
    // ─────────────────────────────────────────────
    @BeforeEach
    public void setUp() {
        // Crear carpetas si no existen
        new File(SCREENSHOTS_DIR).mkdirs();
        new File(LOGS_DIR).mkdirs();

        // Descargar/configurar ChromeDriver automáticamente
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        // Sin '--headless' para que el navegador sea VISIBLE
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.manage().timeouts()
                .implicitlyWait(java.time.Duration.ofSeconds(5));
    }

    // ─────────────────────────────────────────────
    // Limpieza después de cada prueba
    // ─────────────────────────────────────────────
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // ─────────────────────────────────────────────
    // Captura de pantalla
    // ─────────────────────────────────────────────
    /**
     * Toma captura de pantalla y la guarda en screenshots/<testName>_<step>.png
     * 
     * @param testName nombre de la prueba
     * @param step     etiqueta del paso (ej. "inicio", "resultado")
     */
    protected void takeScreenshot(String testName, String step) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String fileName = SCREENSHOTS_DIR + File.separator
                    + testName + "_" + step + ".png";
            Path dest = Paths.get(fileName);
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            log(testName, "Screenshot guardado: " + fileName);
        } catch (IOException e) {
            System.err.println("[ERROR] No se pudo guardar la captura: " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────
    // Logging
    // ─────────────────────────────────────────────
    /**
     * Escribe una línea en logs/<testName>.log con timestamp.
     * 
     * @param testName nombre de la prueba
     * @param message  mensaje a registrar
     */
    protected void log(String testName, String message) {
        String timestamp = LocalDateTime.now().format(TS_FMT);
        String line = "[" + timestamp + "] [" + testName + "] " + message;
        System.out.println(line); // también aparece en consola Maven

        String logFile = LOGS_DIR + File.separator + testName + ".log";
        try (PrintWriter pw = new PrintWriter(new FileWriter(logFile, true))) {
            pw.println(line);
        } catch (IOException e) {
            System.err.println("[ERROR] No se pudo escribir log: " + e.getMessage());
        }
    }
}
