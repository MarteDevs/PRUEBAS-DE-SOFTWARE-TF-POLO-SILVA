package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.tasks.Login;
import edu.pe.cibertec.shooping.ui.ScreenPlayCatalogPage;
import edu.pe.cibertec.shooping.ui.TheMainScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actors.OnStage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Keys;

public class CatalogSteps {

    private Actor actor;

    @Before("@catalogo")
    public void setUp() {
        // Los steps del Background manejan el login y la inicializacion del actor
    }

    @After("@catalogo")
    public void tearDown() {
        // No se necesita limpieza adicional; AppiumHooks gestiona el driver
    }

    @Dado("que el usuario esta logueado en la aplicacion")
    public void elUsuarioEstaLogueado() {
        actor = OnStage.theActorInTheSpotlight();
        Boolean isVisible = TheMainScreen.isVisible().answeredBy(actor);
        Assertions.assertTrue(isVisible,
                "El usuario deberia estar en la pantalla principal despues del login");
    }

    @Dado("que el usuario esta en el catalogo")
    public void elUsuarioEstaEnElCatalogo() {
        actor = OnStage.theActorInTheSpotlight();
        Assertions.assertNotNull(actor, "El actor no deberia ser null");
    }

    @Cuando("navega al catalogo de productos")
    public void navegaAlCatalogo() {
        actor = OnStage.theActorInTheSpotlight();
        Boolean isVisible = TheMainScreen.isVisible().answeredBy(actor);
        Assertions.assertTrue(isVisible, "Deberia estar en la pantalla del catalogo");
    }

    @Entonces("deberia ver la lista de productos disponibles")
    public void deberiaVerListaDeProductos() {
        actor = OnStage.theActorInTheSpotlight();
        boolean isProductListVisible = net.serenitybdd.screenplay.questions.Visibility
                .of(ScreenPlayCatalogPage.PRODUCT_LIST).asBoolean().answeredBy(actor);
        Assertions.assertTrue(isProductListVisible,
                "La lista de productos deberia ser visible en el catalogo");
    }

    @Cuando("busca el producto {string}")
    public void buscaElProducto(String productName) {
        actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(
                Enter.theValue(productName).into(ScreenPlayCatalogPage.SEARCH_BAR),
                Click.on(ScreenPlayCatalogPage.SEARCH_BUTTON)
        );
    }

    @Entonces("deberia ver productos que contengan {string}")
    public void deberiaVerProductosQueContengan(String productName) {
        actor = OnStage.theActorInTheSpotlight();
        boolean productFound = net.serenitybdd.screenplay.questions.Visibility
                .of(ScreenPlayCatalogPage.productWithName(productName))
                .asBoolean().answeredBy(actor);
        Assertions.assertTrue(productFound,
                "Deberia encontrar productos que contengan: " + productName);
    }

    @Cuando("filtra productos por la categoria {string}")
    public void filtraProductosPorCategoria(String category) {
        actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(
                Click.on(ScreenPlayCatalogPage.CATEGORY_FILTER_BUTTON),
                Click.on(ScreenPlayCatalogPage.FILTER_DROPDOWN_BUTTON),
                Click.on(ScreenPlayCatalogPage.ELECTRONICA_OPTION)
        );
    }

    @Entonces("deberia ver solo productos de la categoria {string}")
    public void deberiaVerProductosDeLaCategoria(String category) {
        actor = OnStage.theActorInTheSpotlight();
        boolean categoryVisible = net.serenitybdd.screenplay.questions.Visibility
                .of(ScreenPlayCatalogPage.categoryLabel(category))
                .asBoolean().answeredBy(actor);
        Assertions.assertTrue(categoryVisible,
                "Deberia ver productos de la categoria: " + category);
    }
}
