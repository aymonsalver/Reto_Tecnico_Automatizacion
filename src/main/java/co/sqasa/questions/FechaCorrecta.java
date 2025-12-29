package co.sqasa.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static co.sqasa.ui.PaginaInicioUI.INPUT_FECHA;

public class FechaCorrecta implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        int diaSeleccionado = actor.recall("diaSeleccionado");
        String fechaTexto = INPUT_FECHA.resolveFor(actor).getAttribute("value");

        DateTimeFormatter formateador = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate fechaObtenida = LocalDate.parse(fechaTexto, formateador);
        LocalDate hoy = LocalDate.now();

        return fechaObtenida.getMonthValue() != hoy.getMonthValue() && fechaObtenida.getDayOfMonth() == diaSeleccionado;
    }

    public static FechaCorrecta esCorrecta() {
        return new FechaCorrecta();
    }

}
