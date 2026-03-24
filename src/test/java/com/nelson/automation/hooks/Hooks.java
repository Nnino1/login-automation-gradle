package com.nelson.automation.hooks;

import com.nelson.automation.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.*;

import java.io.IOException;
import java.nio.file.*;

import java.util.logging.Logger;

public class Hooks {

    private static final Logger logger = Logger.getLogger(Hooks.class.getName());

    @After
    public void afterScenario(Scenario scenario) {
        WebDriver driver = DriverManager.getDriver();

        try {
            logger.info("Tomando captura de pantalla para el escenario: " + scenario.getName());
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            Path screenshotsDir = Paths.get("build", "screenshots");
            if (!Files.exists(screenshotsDir)) {
                Files.createDirectories(screenshotsDir);
            }

            String fileName = scenario.getName().replaceAll("[^a-zA-Z0-9-_]", "_") + ".png";
            Path screenshotPath = screenshotsDir.resolve(fileName);
            Files.write(screenshotPath, screenshot);

        } catch (IOException e) {
            logger.severe("Error guardando screenshot: " + e.getMessage());
        }

        logger.info("Cerrando navegador");
        DriverManager.quitDriver();
    }
}