package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import org.openqa.selenium.By;

import static org.junit.Assert.assertEquals;

public class LoginSteps {

    @Given("que ingreso a la pagina de login")
    public void ingresarPaginaLogin() {
        GlobalSteps.driver.get(
                new java.io.File("src/test/resources/login_acmebank.html")
                        .getAbsolutePath()
        );
    }

    @When("ingreso el usuario {string}")
    public void ingresarUsuario(String usuario) {
        GlobalSteps.driver.findElement(By.id("username")).sendKeys(usuario);
    }

    @And("ingreso la contraseña {string}")
    public void ingresarContrasena(String contrasena) {
        GlobalSteps.driver.findElement(By.id("password")).sendKeys(contrasena);
    }

    @And("hago clic en el boton Login")
    public void clicLogin() {
        GlobalSteps.driver.findElement(By.id("loginBtn")).click();
    }

    @Then("se muestra el mensaje {string}")
    public void verificarMensaje(String mensajeEsperado) {
        String mensajeActual = GlobalSteps.driver.findElement(
                By.id("mensaje")
        ).getText();

        assertEquals(mensajeEsperado, mensajeActual);
    }
}