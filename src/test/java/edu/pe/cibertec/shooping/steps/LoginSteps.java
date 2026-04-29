package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.hooks.AppiumHooks;
import edu.pe.cibertec.shooping.tasks.Login;
import edu.pe.cibertec.shooping.ui.TheMainScreen;
import io.appium.java_client.AppiumBy;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginSteps {

    private String email;
    private String password;

    @Given("Andrea opens the shopping Cart application")
    public void opensTheShoopingCartApplication() {
        Actor andrea = OnStage.theActorCalled("Andrea");
        Assertions.assertNotNull(andrea,
                "El actor Andrea deberia estar configurado correctamente en el escenario");
    }

    @When("she enters her email {string} and password {string}")
    public void entersHerEmailAndPassword(String email, String password) {
        this.email = email;
        this.password = password;
        Assertions.assertNotNull(email, "El email no deberia ser null");
        Assertions.assertFalse(email.isBlank(), "El email no deberia estar vacio");
        Assertions.assertNotNull(password, "La contrasena no deberia ser null");
        Assertions.assertFalse(password.isBlank(), "La contrasena no deberia estar vacia");
    }

    @And("she taps the Login button")
    public void tapsTheLoginButton() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Login.withCredentials(email, password));
    }

    @Then("she should see the main screen of the application")
    public void checksTheMainScreenOfTheApplication() {
        Actor actor = OnStage.theActorInTheSpotlight();

        try {
            WebDriverWait wait = new WebDriverWait(AppiumHooks.getDriver(), Duration.ofSeconds(30));
            wait.until(d -> !d.findElements(
                    AppiumBy.xpath("//android.widget.TextView[@text='Productos' or @text='Products']")
            ).isEmpty());
        } catch (Exception e) {
            // Timeout: la Assertion de abajo capturara el fallo con el mensaje correcto
        }
        Boolean isVisible = TheMainScreen.isVisible().answeredBy(actor);
        Assertions.assertTrue(isVisible,
                "Deberia visualizarse la pantalla principal (HomePage) despues de un login exitoso");
    }
}
