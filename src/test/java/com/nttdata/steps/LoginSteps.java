package com.nttdata.steps;

import com.nttdata.page.InicioPage;
import org.openqa.selenium.WebDriver;

public class LoginSteps {
    private InicioPage inicioPage;

    public LoginSteps(WebDriver driver) {
        this.inicioPage = new InicioPage(driver);
    }

    public void typeUser(String user) {
        inicioPage.escribirEmail(user);
    }

    public void typePassword(String password) {
        inicioPage.escribirPassword(password);
    }

    public void login() {
        inicioPage.clickLogin();
    }

    public boolean isLoginExitoso() {
        return inicioPage.existeUsuarioLogueado();
    }

    public boolean isLoginFallido() {
        return inicioPage.existeMensajeError();
    }
}
