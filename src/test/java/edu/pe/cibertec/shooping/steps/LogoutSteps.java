package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.ui.ProfilePage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import org.junit.jupiter.api.Assertions;

public class LogoutSteps {

    private Actor actor;

    @Before("@logout")
    public void setUp() {
    }

    @After("@logout")
    public void tearDown() {
    }

    @Cuando("hace clic en el menu de usuario")
    public void haceClicEnElMenuDeUsuario() {
        actor = OnStage.theActorInTheSpotlight();

        boolean menuVisible = ProfilePage.isLogoutButtonVisible().answeredBy(actor);
        if (!menuVisible) {
            actor.attemptsTo(Click.on(ProfilePage.PROFILE_MENU_BUTTON));
        }

        Assertions.assertTrue(
                ProfilePage.isLogoutButtonVisible().answeredBy(actor),
                "El boton de cerrar sesion deberia ser visible tras abrir el menu"
        );
    }

    @Y("hace clic en cerrar sesion")
    public void haceClicEnCerrarSesion() {
        actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(
                Click.on(ProfilePage.LOGOUT_BUTTON),
                Click.on(ProfilePage.CONFIRM_LOGOUT_BUTTON)
        );
    }

    @Entonces("deberia regresar a la pantalla de login")
    public void deberiaRegresarALaPantallaDeLogin() {
        actor = OnStage.theActorInTheSpotlight();
        boolean loginScreenVisible = net.serenitybdd.screenplay.questions.Visibility
                .of(ProfilePage.LOGIN_SCREEN_EMAIL_FIELD).asBoolean().answeredBy(actor);
        Assertions.assertTrue(loginScreenVisible,
                "Deberia regresar a la pantalla de login despues del logout");
    }
}
