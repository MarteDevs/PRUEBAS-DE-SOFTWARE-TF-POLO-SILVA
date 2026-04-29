package edu.pe.cibertec.shooping.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.targets.Target;

public class TheMainScreen {
    public static final Target HOME_INDICATOR = Target
            .the("main screen indicator")
            .located(AppiumBy.xpath("//android.widget.TextView[@text=\"Productos\" or @text=\"Products\"]"));

    public static final Target SEARCH_INPUT = Target
            .the("Caja de búsqueda")
            .located(AppiumBy.className("android.widget.EditText"));

    public static final Target FIRST_SEARCH_RESULT = Target
            .the("Primer resultado de la búsqueda")
            .located(AppiumBy.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[4]/android.view.View[1]"));

    public static Question<Boolean> isVisible() {
        return Visibility.of(HOME_INDICATOR).asBoolean();
    }
}
