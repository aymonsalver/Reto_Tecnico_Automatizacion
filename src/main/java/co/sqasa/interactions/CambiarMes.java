package co.sqasa.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.sqasa.ui.PaginaInicioUI.BTN_MES_PREVIO;
import static co.sqasa.ui.PaginaInicioUI.BTN_MES_SIGUIENTE;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class CambiarMes implements Interaction {

    private final String direccion;

    public CambiarMes(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        if (direccion.equalsIgnoreCase("siguiente")) {
            actor.attemptsTo(
                    WaitUntil.the(BTN_MES_SIGUIENTE, isClickable()).forNoMoreThan(10).seconds(),
                    Click.on(BTN_MES_SIGUIENTE)
            );
        }

        else if (direccion.equalsIgnoreCase("anterior")) {
            WaitUntil.the(BTN_MES_PREVIO, isClickable()).forNoMoreThan(10).seconds();
            actor.attemptsTo(Click.on(BTN_MES_PREVIO));
        }

        else {
            throw new IllegalArgumentException("Dirección inválida: " + direccion + ". Use 'siguiente' o 'anterior'.");
        }
    }

    public static CambiarMes cambiarA(String direccion) {
        return instrumented(CambiarMes.class, direccion);
    }
}
