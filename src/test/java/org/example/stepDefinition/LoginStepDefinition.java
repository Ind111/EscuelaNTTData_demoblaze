package org.example.stepDefinition;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import org.example.Tasks.NavigateTo;

public class LoginStepDefinition {



    @When("se loguea con su nombre de usuario {string} y contrasenia {string}")
    public void seLogueaConSuNombreDeUsuarioYContrasenia(String arg0, String arg1) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("se realiza el ingreso de manera exitosa")
    public void seRealizaElIngresoDeManeraExitosa() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}
