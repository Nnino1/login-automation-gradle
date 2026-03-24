package com.nelson.automation.steps;

import com.nelson.automation.driver.DriverManager;
import com.nelson.automation.pages.LoginPage;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;

import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {

    private static final Logger logger = Logger.getLogger(LoginSteps.class.getName());

    private WebDriver driver;
    private LoginPage loginPage;

    @Given("que estoy en la página de login")
    public void que_estoy_en_la_pagina_de_login() {
        driver = DriverManager.getDriver();
        logger.info("Abriendo la página de login");
        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    @When("ingreso el usuario {string}")
    public void ingreso_el_usuario(String usuario) {
        logger.info("Ingresando usuario: " + usuario);
        loginPage.setUsername(usuario);
    }

    @When("ingreso la contraseña {string}")
    public void ingreso_la_contrasena(String password) {
        logger.info("Ingresando contraseña");
        loginPage.setPassword(password);
    }

    @When("hago clic en el botón de login")
    public void hago_clic_en_el_boton_de_login() {
        logger.info("Haciendo clic en login");
        loginPage.clickLogin();
    }

    @Then("veo un mensaje de éxito")
    public void veo_un_mensaje_de_exito() {
        String message = loginPage.getMessageText();
        logger.info("Mensaje recibido: " + message);
        assertTrue(message.toLowerCase().contains("you logged into a secure area"));
    }

    @Then("veo un mensaje de error")
    public void veo_un_mensaje_de_error() {
        String message = loginPage.getMessageText();
        logger.info("Mensaje recibido: " + message);
        assertTrue(message.toLowerCase().contains("invalid"));
    }
}