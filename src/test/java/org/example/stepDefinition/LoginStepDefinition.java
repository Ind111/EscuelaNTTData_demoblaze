package org.example.stepDefinition;


import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.Tasks.LoginUsuario;


import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LoginStepDefinition {


    @When("se loguea con su nombre de usuario {string} y contrasenia {string}")
    public void seLogueaConSuNombreDeUsuarioYContrasenia(String usuario, String password) {
        theActorInTheSpotlight().attemptsTo(LoginUsuario.withData(usuario, password));
    }

    @Then("se realiza el ingreso de manera exitosa")
    public void seRealizaElIngresoDeManeraExitosa() {
        System.out.println("Login Exitoso");
    }
}
