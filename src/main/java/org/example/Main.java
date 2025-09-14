package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;

public class Main {
    public static void main(String[] args) {
        Inicio config = new Inicio();
        WebDriver driver = config.iniciarNavegador();

        try {
            // 1️⃣ EjecucionPrueba en pestaña principal
            EjecucionPrueba ejecucionPrueba = new EjecucionPrueba(driver);
            ejecucionPrueba.realizarPrueba(); // ya genera su propio PDF

            // 2️⃣ Nueva pestaña para PortalAdmin
            WebDriver tabPortalAdmin = driver.switchTo().newWindow(WindowType.TAB);
            tabPortalAdmin.get("https://bioseguridad.godoycordoba.com/Admin");
            PortalAdmin portalAdmin = new PortalAdmin(tabPortalAdmin, null); // puede manejar su propia lista
            portalAdmin.realizarPrueba2(); // aquí también generar PDF interno

            // 3️⃣ Nueva pestaña para Evaluaciones
            WebDriver tabEvaluaciones = driver.switchTo().newWindow(WindowType.TAB);
            tabEvaluaciones.get("https://bioseguridad.godoycordoba.com");
            Evaluaciones evaluaciones = new Evaluaciones(tabEvaluaciones);
            evaluaciones.realizarPrueba3(); // generar PDF interno

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            config.cerrar();
        }
    }
}

