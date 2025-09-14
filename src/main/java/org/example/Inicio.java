package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Inicio {
    public WebDriver driver;

    public WebDriver iniciarNavegador() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        // ⚠️ Aquí defines tu perfil real de Chrome
        options.addArguments("Users/Alejandro/AppData/Local/Google/Chrome");
        options.addArguments("profile-directory=Profile 6"); // ⚠️ Usa el nombre exacto de tu perfil

        // Opcional: mejora compatibilidad
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-gpu");

        driver = new ChromeDriver(options);
        driver.get("https://bioseguridad.godoycordoba.com");
        driver.manage().window().maximize();

        return driver;
    }

    public void cerrar() {
        if (driver != null) {
            // driver.quit(); // Lo puedes activar si quieres cerrar automáticamente
        }
    }
}

