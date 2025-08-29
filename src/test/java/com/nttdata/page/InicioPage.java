package com.nttdata.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class InicioPage {
    private WebDriver driver;

    private By inputEmail = By.id("field-email");
    private By inputPassword = By.id("field-password");
    private By btnLogin = By.id("submit-login");
    private By mensajeError = By.cssSelector(".alert-danger"); // mensaje error
    private By usuarioLogueado = By.cssSelector(".account");

    public InicioPage(WebDriver driver) {
        this.driver = driver;
    }

    public void escribirEmail(String email) {
        driver.findElement(inputEmail).clear();
        driver.findElement(inputEmail).sendKeys(email);
    }

    public void escribirPassword(String password) {
        driver.findElement(inputPassword).clear();
        driver.findElement(inputPassword).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(btnLogin).click();
    }

    public boolean existeUsuarioLogueado() {
        return !driver.findElements(usuarioLogueado).isEmpty();
    }

    public boolean existeMensajeError() {
        return !driver.findElements(mensajeError).isEmpty();
    }
}
