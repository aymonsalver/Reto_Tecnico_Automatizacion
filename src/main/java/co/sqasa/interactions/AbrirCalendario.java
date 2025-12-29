package co.sqasa.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.sqasa.ui.PaginaInicioUI.INPUT_FECHA;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirCalendario implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(INPUT_FECHA, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(INPUT_FECHA)
        );
    }

    public static AbrirCalendario abrir() {
        return instrumented(AbrirCalendario.class);
    }
}
