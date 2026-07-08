package org.example.stepDefinition;

import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.Actor;
import org.example.Tasks.NavigateTo;

public class HookStepDefinition {
    @Given("el {actor} esta en la pagina de inicio")
    public void elUsuarioEstaEnLaPaginaDeInicio(Actor actor) {
        actor.attemptsTo(NavigateTo.theHomePage());
    }
}
