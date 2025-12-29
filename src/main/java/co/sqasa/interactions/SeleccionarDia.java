package co.sqasa.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;

import static co.sqasa.ui.PaginaInicioUI.BTN_DIA;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class SeleccionarDia implements Interaction {

    private final int dia;

    public SeleccionarDia(int dia) {
        this.dia = dia;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(BTN_DIA.of(String.valueOf(dia)))
        );
    }

    public static SeleccionarDia diaCalendario(int dia) {
        return instrumented(SeleccionarDia.class, dia);
    }
}
