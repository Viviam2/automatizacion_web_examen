package com.nttdata.stepsdefinitions;

import com.nttdata.steps.LoginSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import static com.nttdata.core.DriverManager.getDriver;
import static com.nttdata.core.DriverManager.screenShot;
import static org.junit.Assert.assertTrue;

public class InicioSesionDef {
    private WebDriver driver;
    private LoginSteps loginSteps;


    @Given("que estoy en la pagina principal de la tienda")
    public void queEstoyEnLaPaginaPrincipalDeLaTienda() {
    driver = getDriver();
    driver.get("https://qalab.bensg.com/store/pe/iniciar-sesion?back=https%3A%2F%2Fqalab.bensg.com%2Fstore%2Fpe%2F");
    loginSteps = new LoginSteps(driver);
    screenShot();
    }

    @When("ingreso mi usuario {string} y mi contraseña {string}")
    public void ingresoMiUsuarioYMiContraseña(String user, String password) {
        loginSteps.typeUser(user);
        loginSteps.typePassword(password);
        screenShot();
    }

    @And("hago clic al boton iniciar sesion")
    public void hagoClicAlBotonIniciarSesion() {
    loginSteps.login();
    screenShot();
    }

    @Then("me debo autenticar {string}")
    public void meDeboAutenticar(String respuesta) {
        boolean validacion;

        if (respuesta.equalsIgnoreCase("usuario exitoso")) {
            validacion = loginSteps.isLoginExitoso();
        } else {
            validacion = loginSteps.isLoginFallido();
        }

        screenShot();
        assertTrue("La validación no coincide: " + respuesta, validacion);

    }
}
