package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.ui.CheckoutPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actors.OnStage;
import org.junit.jupiter.api.Assertions;

public class CheckoutSteps {

    private Actor actor;

    @Before("@checkout")
    public void setUp() {

    }

    @After("@checkout")
    public void tearDown() {

    }

    @Dado("que el usuario tiene productos en el carrito")
    public void elUsuarioTieneProductosEnElCarrito() {
        actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(
                Click.on(CheckoutPage.ADD_TO_CART_BUTTON_FIRST_PRODUCT),
                Click.on(CheckoutPage.CART_ICON)
        );

        try {
            org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(edu.pe.cibertec.shooping.hooks.AppiumHooks.getDriver(), java.time.Duration.ofSeconds(15));
            wait.until(d -> !d.findElements(io.appium.java_client.AppiumBy.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[3]")).isEmpty());
        } catch (Exception e) {}

        boolean isCartListVisible = net.serenitybdd.screenplay.questions.Visibility
                .of(CheckoutPage.CART_LIST_CONTAINER).asBoolean().answeredBy(actor);
        Assertions.assertTrue(isCartListVisible,
                "Deberia visualizarse la lista de procesos o productos en el carrito");
    }

    @Dado("que el usuario tiene el carrito vacio")
    public void elUsuarioTieneElCarritoVacio() {
        actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(Click.on(CheckoutPage.CART_ICON));
        Assertions.assertNotNull(actor,
                "El actor deberia estar configurado con carrito vacio");
    }

    @Cuando("procede al checkout")
    public void procedeAlCheckout() {
        actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(Click.on(CheckoutPage.CHECKOUT_BUTTON));
    }

    @Cuando("intenta proceder al checkout")
    public void intentaProcederAlCheckout() {
        actor = OnStage.theActorInTheSpotlight();
        try {
            actor.attemptsTo(Click.on(CheckoutPage.CHECKOUT_BUTTON));
        } catch (Exception e) {
            // Si ocurre una excepcion, se procesara en la asercion de mensaje de carrito vacio
        }
    }

    @Y("ingresa los datos de envio")
    public void ingresaLosDatosDeEnvio() {
        actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(
                Click.on(CheckoutPage.SHIPPING_METHOD_RADIO)
        );
    }

    @Y("confirma la compra")
    public void confirmaLaCompra() {
        actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(Click.on(CheckoutPage.CONFIRM_PAYMENT_BUTTON));
    }

    @Entonces("deberia ver el mensaje de compra exitosa")
    public void deberiaVerMensajeDeCompraExitosa() {
        try {
            org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(edu.pe.cibertec.shooping.hooks.AppiumHooks.getDriver(), java.time.Duration.ofSeconds(15));
            wait.until(d -> !d.findElements(io.appium.java_client.AppiumBy.xpath("//android.widget.TextView[@text='¡Pedido Confirmado!']")).isEmpty());
        } catch (Exception e) {
                // Timeout, se procesara en la asercion inferior
        }

        actor = OnStage.theActorInTheSpotlight();
        boolean successVisible = net.serenitybdd.screenplay.questions.Visibility
                .of(CheckoutPage.SUCCESS_MESSAGE).asBoolean().answeredBy(actor);
        Assertions.assertTrue(successVisible,
                "Deberia visualizarse el mensaje de compra exitosa");
    }

    @Entonces("deberia ver mensaje de carrito vacio")
    public void deberiaVerMensajeDeCarritoVacio() {
        try {
            org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(edu.pe.cibertec.shooping.hooks.AppiumHooks.getDriver(), java.time.Duration.ofSeconds(15));
            wait.until(d -> !d.findElements(io.appium.java_client.AppiumBy.xpath("//android.widget.TextView[@text='Tu carrito está vacío']")).isEmpty());
        } catch (Exception e) {
            // Timeout, se procesara en la asercion inferior
        }

        actor = OnStage.theActorInTheSpotlight();
        boolean emptyVisible = net.serenitybdd.screenplay.questions.Visibility
                .of(CheckoutPage.EMPTY_CART_MESSAGE).asBoolean().answeredBy(actor);
        Assertions.assertTrue(emptyVisible,
                "Deberia visualizarse el mensaje de carrito vacio");
    }

    @Y("intenta confirmar la compra sin ingresar direccion de envio")
    public void intentaConfirmarSinDireccion() {
        actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(
                net.serenitybdd.screenplay.actions.Clear.field(CheckoutPage.SHIPPING_ADDRESS_FIELD),
                net.serenitybdd.screenplay.actions.Clear.field(CheckoutPage.CITY_FIELD),
                net.serenitybdd.screenplay.actions.Clear.field(CheckoutPage.ZIP_CODE_FIELD),
                Click.on(CheckoutPage.SHIPPING_METHOD_RADIO),
                Click.on(CheckoutPage.CONFIRM_PAYMENT_BUTTON)
        );
    }

    @Entonces("deberia ver un mensaje de error de direccion requerida")
    public void deberiaVerErrorDeDireccionRequerida() {
        try {
            org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(edu.pe.cibertec.shooping.hooks.AppiumHooks.getDriver(), java.time.Duration.ofSeconds(15));
            wait.until(d -> !d.findElements(io.appium.java_client.AppiumBy.xpath("//android.widget.TextView[@text='La dirección es requerida']")).isEmpty());
        } catch (Exception e) {
            // Timeout, se procesara en la asercion inferior
        }

        actor = OnStage.theActorInTheSpotlight();
        boolean errorVisible = net.serenitybdd.screenplay.questions.Visibility
                .of(CheckoutPage.ERROR_ADDRESS_MESSAGE).asBoolean().answeredBy(actor);
        Assertions.assertTrue(errorVisible,
                "Deberia mostrarse un mensaje de error indicando que la direccion es requerida");
    }
}
