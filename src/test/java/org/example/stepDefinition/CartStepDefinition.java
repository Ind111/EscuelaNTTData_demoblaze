package org.example.stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.Tasks.AddToCart;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CartStepDefinition {
    @When("selecciona el producto {string}")
    public void seleccionaElProducto(String product) {
        theActorInTheSpotlight().attemptsTo(AddToCart.seleccionarProducto(product));
    }

    @And("agrega el {string} al carrito")
    public void agregaElAlCarrito(String product) {
        theActorInTheSpotlight().attemptsTo(AddToCart.agregarAlCarrito(product));
    }

    @Then("visualiza el producto {string} en el carrito")
    public void visualizaElProductoEnElCarrito(String product) {
        theActorInTheSpotlight().attemptsTo(AddToCart.verificarProducto(product));
    }


}
