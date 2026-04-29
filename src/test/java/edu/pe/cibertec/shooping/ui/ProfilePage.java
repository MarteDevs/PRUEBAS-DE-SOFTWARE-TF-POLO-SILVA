package edu.pe.cibertec.shooping.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.targets.Target;

public class ProfilePage {

    // 1. Boton de menu de perfil
    public static final Target PROFILE_MENU_BUTTON = Target
            .the("boton de menu de perfil")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[6]/android.view.View/android.view.View[4]/android.view.View[2]"));

    // 2. Boton de cerrar sesion en el menu
    public static final Target LOGOUT_BUTTON = Target
            .the("boton de cerrar sesion")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View[2]/android.widget.Button"));

    // 3. Boton de confirmacion "Si, cerrar sesion"
    public static final Target CONFIRM_LOGOUT_BUTTON = Target
            .the("boton de confirmar cerrar sesion")
            .located(AppiumBy.xpath(
                    "//android.widget.TextView[@text=\"Sí, cerrar sesión\"]"));

    // Campo de email en pantalla de login (para verificar que se cerro sesion)
    public static final Target LOGIN_SCREEN_EMAIL_FIELD = Target
            .the("campo de email en pantalla de login")
            .located(AppiumBy.xpath("//android.widget.EditText[1]"));

    // Nombre de usuario visible en la sesion activa
    public static final Target USERNAME_LABEL = Target
            .the("nombre de usuario en sesion")
            .located(AppiumBy.xpath(
                    "//android.widget.TextView[@content-desc='username' " +
                    "or @content-desc='user_name' " +
                    "or @content-desc='user-name']"));

    public static Question<Boolean> isLogoutButtonVisible() {
        return Visibility.of(LOGOUT_BUTTON).asBoolean();
    }

    public static Question<String> getCurrentUsername() {
        return Text.of(USERNAME_LABEL);
    }

    public static void clickLogout(net.serenitybdd.screenplay.Actor actor) {
        actor.attemptsTo(
                net.serenitybdd.screenplay.actions.Click.on(PROFILE_MENU_BUTTON),
                net.serenitybdd.screenplay.actions.Click.on(LOGOUT_BUTTON),
                net.serenitybdd.screenplay.actions.Click.on(CONFIRM_LOGOUT_BUTTON)
        );
    }
}
