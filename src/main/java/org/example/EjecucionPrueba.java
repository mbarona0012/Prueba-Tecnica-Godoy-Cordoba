package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class EjecucionPrueba {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final List<String> imagenes = new ArrayList<>(); // rutas de screenshots

    public EjecucionPrueba(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void realizarPrueba() {
        ingresarCredenciales("Alejandro", "Manuel123");
        manejarMensajeError();
    }

    private void ingresarCredenciales(String usuario, String clave) {
        WebElement campoUsuario = wait.until(ExpectedConditions.elementToBeClickable(By.id("TxtUsuario_I")));
        WebElement campoClave = driver.findElement(By.id("TxtClave_I"));
        WebElement botonIngresar = driver.findElement(By.id("BtnIngresar_CD"));

        campoUsuario.clear();
        campoUsuario.sendKeys(usuario);
        capturarEvidencia("usuario_ingresado");

        campoClave.clear();
        campoClave.sendKeys(clave);
        capturarEvidencia("clave_ingresada");

        botonIngresar.click();
        capturarEvidencia("click_login");
    }

    private void manejarMensajeError() {
        try {
            WebElement mensajeError = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("lblRes")));
            String texto = mensajeError.getText();
            System.out.println("Mensaje recibido: " + texto);
            capturarEvidencia("mensaje_error");

            if (texto.contains("Datos incorrectos")) {
                redirigirARegistro();
            }
        } catch (TimeoutException e) {
            System.out.println("No apareció mensaje de error visible.");
        }
    }

    private void redirigirARegistro() {
        System.out.println("Redirigiendo al formulario de registro...");
        WebElement botonRegistro = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"sidebar\"]/div/p/a")));
        botonRegistro.click();
        capturarEvidencia("pantalla_registro");

        WebElement razonSocial = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"TxtNombre_I\"]")));
        razonSocial.sendKeys("Jabse");
        capturarEvidencia("razon_social");

        WebElement nit = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"TxtNit_I\"]")));
        nit.clear();
        nit.sendKeys("801459869");
        capturarEvidencia("nit");

        WebElement sector = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"LstSector_I\"]")));
        sector.sendKeys("Caficultor");
        capturarEvidencia("sector");

        WebElement telefono = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"TxtTelefono_I\"]")));
        telefono.sendKeys("7805424");
        capturarEvidencia("telefono");

        WebElement correo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"TxtCorreo_I\"]")));
        correo.sendKeys("prueba00123@gmail.com");
        capturarEvidencia("correo");

        WebElement contrasena = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"TxtClave_I\"]")));
        contrasena.sendKeys("Prueba123*");
        capturarEvidencia("clave_registro");

        WebElement btnRegistrar = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"BtnRegistrar_CD\"]")));
        btnRegistrar.click();
        capturarEvidencia("Registrar");
    }

    private void capturarEvidencia(String nombre) {
        String ruta = ScreenshotUtil.takeScreenshot(driver, nombre);
        imagenes.add(ruta);
    }

    // ✅ Getter de imágenes
    public List<String> getImagenes() {
        return imagenes;
    }
}








