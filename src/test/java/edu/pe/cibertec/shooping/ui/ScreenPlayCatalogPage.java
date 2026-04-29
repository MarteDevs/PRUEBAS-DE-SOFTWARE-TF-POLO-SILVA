package edu.pe.cibertec.shooping.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ScreenPlayCatalogPage {

    public static final Target PRODUCT_LIST = Target
            .the("lista de productos del catalogo")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[4]"));

    public static final Target SEARCH_BAR = Target
            .the("barra de busqueda del catalogo")
            .located(AppiumBy.xpath("//android.widget.EditText"));

    public static final Target SEARCH_BUTTON = Target
            .the("boton de buscar")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[4]/android.view.View/android.view.View[3]/android.widget.Button"));

    public static final Target CATEGORY_FILTER_BUTTON = Target
            .the("boton de filtro por categoria")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[6]/android.view.View/android.view.View[2]/android.view.View[2]"));

    public static final Target FILTER_DROPDOWN_BUTTON = Target
            .the("desplegable de categorias")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[1]"));

    public static final Target ELECTRONICA_OPTION = Target
            .the("opcion de categoria Electronica")
            .located(AppiumBy.xpath(
                    "//android.widget.TextView[@text=\"Electrónica\"]"));

    public static final Target FIRST_PRODUCT = Target
            .the("primer producto de la lista")
            .located(AppiumBy.xpath(
                    "(//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[4]/android.view.View)[1]"));

    public static Target productWithName(String name) {
        return Target.the("producto con nombre: " + name)
                .located(AppiumBy.xpath(
                        "//android.widget.TextView[contains(@text, '" + name + "')]"));
    }

    public static Target categoryLabel(String category) {
        String accentedCategory = category.equals("Electronica") ? "Electrónica" : category;
        return Target.the("etiqueta de categoria: " + category)
                .located(AppiumBy.xpath(
                        "//android.widget.TextView[@text='" + category + "' or @text='" + accentedCategory + "']"));
    }
}
