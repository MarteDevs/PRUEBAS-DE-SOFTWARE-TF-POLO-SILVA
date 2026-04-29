package edu.pe.cibertec.shooping.tasks;

import edu.pe.cibertec.shooping.ui.TheMainScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.openqa.selenium.Keys;

public class SearchProduct implements Task {

    private final String productName;

    public SearchProduct(String productName) {
        this.productName = productName;
    }

    public static SearchProduct withName(String productName) {
        return new SearchProduct(productName);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(productName).into(TheMainScreen.SEARCH_INPUT),
                Click.on(TheMainScreen.FIRST_SEARCH_RESULT)
        );
    }
}
