package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Evaluaciones {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final List<String> imagenes = new ArrayList<>();

    public Evaluaciones(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void realizarPrueba3() {
        ingresarCredenciales("testqa@godoycordoba.com", "12345");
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
        } catch (TimeoutException e) {
            System.out.println("No apareció mensaje de error visible.");
        }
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

