package org.example.Tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.HomePage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;


public class AddToCart implements Task {
    private final String product;
    private final Fase fase;

    private enum Fase {
        SELECCIONAR, AGREGAR, VERIFICAR
    }
    public AddToCart(String product, Fase fase){
        this.product = product;
        this.fase = fase;
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
        switch (fase){
            case SELECCIONAR:
                actor.attemptsTo(
                        Click.on(HomePage.PRODUCT_BY_NAME.of(product))
                );
                break;
            case AGREGAR:
                actor.attemptsTo(
                        Click.on(HomePage.BTN_ADD_TO_CART)
                );
                actor.attemptsTo(
                        AcceptAlert.value()
                );
                actor.attemptsTo(
                        Click.on(HomePage.NAV_CART)
                );
                break;
            case VERIFICAR:
                actor.attemptsTo(
                        WaitUntil.the(HomePage.PRODUCT_IN_CART.of(product), isVisible())
                );
                break;
        }
        try {     // Pausa la ejecución durante 3000 milisegundos (3 segundos)
            Thread.sleep(3000); } catch (InterruptedException e) {     e.printStackTrace(); }
    }

    public static Performable seleccionarProducto(String product){
        return new AddToCart(product,Fase.SELECCIONAR);
    }
    public static Performable agregarAlCarrito(String product) {
        return new AddToCart(product,Fase.AGREGAR);
    }
    public static Performable verificarProducto(String product){
        return new AddToCart(product, Fase.VERIFICAR);
    }
}
