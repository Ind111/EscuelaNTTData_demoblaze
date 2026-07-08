package org.example.Tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.HomePage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginUsuario implements Task {
    private final String username;
    private final String password;
    public LoginUsuario(String username, String password){
        this.username = username;
        this.password = password;
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(HomePage.BTN_LOGIN),
                WaitUntil.the(HomePage.LOGIN_USERNAME, isVisible()).forNoMoreThan(5).seconds(),

                Enter.theValue(username).into(HomePage.LOGIN_USERNAME),
                Enter.theValue(password).into(HomePage.LOGIN_PASSWORD),
                Click.on(HomePage.BTN_LOGIN2)
        );
        try {     // Pausa la ejecución durante 3000 milisegundos (3 segundos)
            Thread.sleep(3000); } catch (InterruptedException e) {     e.printStackTrace(); }
    }

    public static Performable withData(String username, String password) {
        return new LoginUsuario(username,password);
    }
}
