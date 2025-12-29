package co.sqasa.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.sqasa.ui.PaginaInicioUI.IFRAME_CALENDARIO;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CambiarAlMarcoCalendario implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(IFRAME_CALENDARIO, isVisible()).forNoMoreThan(10).seconds(),
                Switch.toFrame(IFRAME_CALENDARIO.resolveFor(actor))
        );
    }

    public static CambiarAlMarcoCalendario cambiar() {
        return instrumented(CambiarAlMarcoCalendario.class);
    }
}
