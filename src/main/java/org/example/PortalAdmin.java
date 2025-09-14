package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * PortalAdmin completo: login, crear sector, tema, subtema y preguntas.
 * Constructor: PortalAdmin(WebDriver driver, List<String> screenshots)
 *
 * Requiere ScreenshotUtil.takeScreenshot(WebDriver driver, String name)
 * que retorne la ruta del archivo generado.
 */
public class PortalAdmin {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final List<String> screenshots;

    public PortalAdmin(WebDriver driver, List<String> screenshots) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.screenshots = screenshots;
    }

    public void realizarPrueba2() {
        System.out.println("Inicio realizarPrueba2");
        try {
            ingresarCredenciales("bioadmin", "B10@dm1n");
        } catch (Exception e) {
            System.out.println("Error en login: " + e.getMessage());
            safeCapture("error_login");
        }

        // Crear Sectores
        for (int s = 1; s <= 3; s++) {
            try {
                crearSector("Prueba" + s, "110" + s, "Sector_" + s);
            } catch (Exception e) {
                System.out.println("Error crearSector " + s + ": " + e.getMessage());
                safeCapture("error_sector_" + s);
            }
        }

        // Crear Temas
        for (int i = 1; i <= 3; i++) {
            try {
                crearTema("Prueba" + i, "110" + i, "123" + i, "Tema_" + i);
            } catch (Exception e) {
                System.out.println("Error crearTema " + i + ": " + e.getMessage());
                safeCapture("error_tema_" + i);
            }
        }

        // Crear Subtemas
        for (int e = 1; e <= 3; e++) {
            try {
                crearSubTema("Prueba" + e, "110" + e, "123" + e, "15" + e, "Subtema_" + e);
            } catch (Exception ex) {
                System.out.println("Error crearSubTema " + e + ": " + ex.getMessage());
                safeCapture("error_subtema_" + e);
            }
        }

        // Crear Preguntas
        for (int f = 1; f <= 3; f++) {
            try {
                crearPreguntas("Prueba", "Medidas de Bioseguridad", "Distanciamiento físico",
                        "¿conserva la distancia adecuada?", "Tener distancia", "Pregunta_" + f);
            } catch (Exception ex) {
                System.out.println("Error crearPreguntas " + f + ": " + ex.getMessage());
                safeCapture("error_pregunta_" + f);
            }
        }

        System.out.println("Fin realizarPrueba2");
    }

    /* ------------------ Acciones (login / CRUD) ------------------ */

    private void ingresarCredenciales(String usuario, String clave) {
        System.out.println("Ingresando credenciales...");
        WebElement campoUsuario = wait.until(ExpectedConditions.elementToBeClickable(By.id("TxtUsuario_I")));
        safeClearAndType(campoUsuario, usuario);

        WebElement campoClave = wait.until(ExpectedConditions.elementToBeClickable(By.id("TxtClave_I")));
        safeClearAndType(campoClave, clave);

        WebElement botonIngresar = wait.until(ExpectedConditions.elementToBeClickable(By.id("BtnIngresar")));
        safeClick(botonIngresar);

        waitForLoadingToFinish();
        safeCapture("Login");
    }

    private void crearSector(String sector, String tema, String nombreCaptura) {
        System.out.println("Crear sector: " + sector);
        clickMenuItem(3); // menú item para Sectores
        WebElement btnNuevo = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridSector_DXCBtn0_CD")));
        safeClick(btnNuevo);

        WebElement campoSector = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridSector_DXEditor1_I")));
        safeClearAndType(campoSector, sector);

        WebElement campoTema = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridSector_DXEditor2_I")));
        safeClearAndType(campoTema, tema);

        WebElement btnActualizar = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridSector_DXCBtn1_CD")));
        safeClick(btnActualizar);

        waitForLoadingToFinish();
        safeCapture(nombreCaptura);
    }

    private void crearTema(String sector, String tema, String subtema, String nombreCaptura) {
        System.out.println("Crear tema: " + tema);
        clickMenuItem(4); // menú item para Temas
        WebElement btnNuevo = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridTema_DXCBtn0_CD")));
        safeClick(btnNuevo);

        WebElement campoSector = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridTema_DXEditor1_I")));
        safeClearAndType(campoSector, sector);

        WebElement campoTema = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridTema_DXEditor2_I")));
        safeClearAndType(campoTema, tema);

        WebElement campoSubtema = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridTema_DXEditor3_I")));
        safeClearAndType(campoSubtema, subtema);

        WebElement btnActualizar = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridTema_DXCBtn1_CD")));
        safeClick(btnActualizar);

        waitForLoadingToFinish();
        safeCapture(nombreCaptura);
    }

    private void crearSubTema(String sector, String tema, String subtema, String preguntas, String nombreCaptura) {
        System.out.println("Crear subtema: " + subtema);
        clickMenuItem(5); // menú item para Subtemas
        WebElement btnNuevo = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridSubtema_DXCBtn0_CD")));
        safeClick(btnNuevo);

        WebElement campoSector = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridSubtema_DXEditor1_I")));
        safeClearAndType(campoSector, sector);

        WebElement campoTema = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridSubtema_DXEditor2_I")));
        safeClearAndType(campoTema, tema);

        WebElement campoSubtema = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridSubtema_DXEditor3_I")));
        safeClearAndType(campoSubtema, subtema);

        WebElement campoPreguntas = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridSubtema_DXEditor4_I")));
        safeClearAndType(campoPreguntas, preguntas);

        WebElement btnActualizar = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridSubtema_DXCBtn1_CD")));
        safeClick(btnActualizar);

        waitForLoadingToFinish();
        safeCapture(nombreCaptura);
    }

    private void crearPreguntas(String sector, String tema, String subtema, String pregunta, String recomendacion, String nombreCaptura) {
        System.out.println("Crear pregunta: " + pregunta);
        clickMenuItem(6); // menú item para Preguntas
        WebElement btnNuevo = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridPregunta_DXCBtn0_CD")));
        safeClick(btnNuevo);

        WebElement campoSector = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridPregunta_DXEditor1_I")));
        safeClearAndType(campoSector, sector);

        WebElement campoTema = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridPregunta_DXEditor2_I")));
        safeClearAndType(campoTema, tema);

        WebElement campoSubtema = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridPregunta_DXEditor3_I")));
        safeClearAndType(campoSubtema, subtema);

        WebElement campoPregunta = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridPregunta_DXEditor4_I")));
        safeClearAndType(campoPregunta, pregunta);

        // Recomendación: algunos formularios usan DXEditor5_I para recomendación; probamos 5 luego 4
        try {
            WebElement campoRecomendacion = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridPregunta_DXEditor5_I")));
            safeClearAndType(campoRecomendacion, recomendacion);
        } catch (Exception ex) {
            // fallback si no existe el id 5
            try {
                WebElement campoRecomendacionAlt = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridPregunta_DXEditor4_I")));
                safeClearAndType(campoRecomendacionAlt, recomendacion);
            } catch (Exception ignored) {
                System.out.println("No se encontró campo Recomendacion por id; continuar.");
            }
        }

        WebElement btnActualizar = wait.until(ExpectedConditions.elementToBeClickable(By.id("ContentPlaceHolder_GridPregunta_DXCBtn1_CD")));
        safeClick(btnActualizar);

        waitForLoadingToFinish();
        safeCapture(nombreCaptura);
    }

    /* ------------------ Helpers ------------------ */

    // Click de menú por posición (li[index])
    private void clickMenuItem(int position) {
        String xpathMenu = "/html/body/div[1]/div/div[1]/div/ul/li[" + position + "]/a/i";
        try {
            WebElement menuBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpathMenu)));
            safeClick(menuBtn);
            Thread.sleep(400);
            waitForLoadingToFinish();
        } catch (Exception e) {
            System.out.println("No se pudo clickear menu item " + position + ": " + e.getMessage());
        }
    }

    // safeClick: intenta click normal; si falla usa JS click
    private void safeClick(WebElement el) {
        try {
            el.click();
        } catch (ElementClickInterceptedException | StaleElementReferenceException ex) {
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
            } catch (Exception e) {
                System.out.println("safeClick falló: " + e.getMessage());
            }
        } catch (Exception ex) {
            System.out.println("safeClick excepción: " + ex.getMessage());
        }
    }

    private void safeClearAndType(WebElement el, String text) {
        try {
            el.clear();
            el.sendKeys(text);
        } catch (Exception e) {
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", el, text);
            } catch (Exception ex) {
                System.out.println("safeClearAndType error: " + ex.getMessage());
            }
        }
    }

    // Toma screenshot sin lanzar excepción y guarda en la lista
    private void safeCapture(String name) {
        try {
            String ruta = ScreenshotUtil.takeScreenshot(driver, name); // debe devolver ruta
            if (ruta != null) screenshots.add(ruta);
        } catch (Exception e) {
            System.out.println("No se pudo guardar screenshot " + name + ": " + e.getMessage());
        }
    }

    // Espera varios overlays comunes a desaparecer
    private void waitForLoadingToFinish() {
        String[] possibleSelectors = {
                ".dx-loading-panel", ".loading", ".overlay", ".blockUI", ".raDivLoad", ".spinner"
        };

        for (String sel : possibleSelectors) {
            try {
                WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(4));
                shortWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(sel)));
            } catch (Exception ignored) { /* no existe o no desaparece en 4s */ }
        }

        try { Thread.sleep(350); } catch (InterruptedException ignored) {}
    }
    
    public List<String> getScreenshots() {
    return screenshots;
}
}


