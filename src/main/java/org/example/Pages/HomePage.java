package org.example.Pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

@DefaultUrl("https://www.demoblaze.com/")
public class HomePage extends PageObject {

    public static final Target BTN_SIGN_UP = Target.the("Boton para hacer el registro")
            .located(By.id("signin2"));

    public static final Target REGISTER = Target.the("Nombre de usuario")
            .located(By.id("sign-username"));

    public static final Target PASS_WORD = Target.the("Contraseña")
            .located(By.id("sign-password"));

    public static final Target BTN_REGISTRAR = Target.the("Boton Registrar")
            .located(By.xpath("//button[text()='Sign up']"));


    //LOGIN

    public static final Target BTN_LOGIN = Target.the("Boton Login")
            .located(By.id("login2"));
    public static final Target LOGIN_USERNAME = Target.the("Nombre de usuario")
            .located(By.id("loginusername"));
    public static final Target LOGIN_PASSWORD = Target.the("Contraseña")
            .located(By.id("loginpassword"));
    public static final Target BTN_LOGIN2 = Target.the("Boton de ingreso")
            .located(By.xpath("//button[text()='Log in']"));
}
