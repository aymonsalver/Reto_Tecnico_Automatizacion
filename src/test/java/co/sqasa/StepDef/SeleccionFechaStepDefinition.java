package co.sqasa.StepDef;

import co.sqasa.interactions.AbrirCalendario;
import co.sqasa.interactions.CambiarAlMarcoCalendario;
import co.sqasa.interactions.CambiarMes;
import co.sqasa.interactions.SeleccionarDia;
import co.sqasa.questions.FechaCorrecta;
import co.sqasa.tasks.AbrirNavegadorTask;
import cucumber.api.java.Before;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Dado;
import cucumber.api.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.setTheStage;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static org.hamcrest.Matchers.equalTo;

public class SeleccionFechaStepDefinition {

    @Before
    public void setUp() {
        setTheStage(new OnlineCast());
    }


    // Antecedente
    @Dado("^que el usuario se encuentra en la pagina de seleccion de fechas$")
    public void queElUsuarioSeEncuentraEnLaPaginaDeSeleccionDeFechas() {
        theActorCalled("Tester").wasAbleTo(
                AbrirNavegadorTask.open()
        );
    }


    // Escenario: Seleccionar una fecha del mes anterior
    @Cuando("^el usuario abre el calendario emergente en el campo de entrada de fecha$")
    public void elUsuarioAbreElCalendarioEmergenteEnElCampoDeEntradaDeFecha() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CambiarAlMarcoCalendario.cambiar(),
                AbrirCalendario.abrir()
        );
    }

    @Cuando("^el usuario navega al mes anterior en el calendario$")
    public void elUsuarioNavegaAlMesAnteriorEnElCalendario() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CambiarMes.cambiarA("anterior")
        );
    }

    @Cuando("^el usuario selecciona el dia (\\d+) del mes$")
    public void elUsuarioSeleccionaElDiaDelMes(int dia) {
        OnStage.theActorInTheSpotlight().remember("diaSeleccionado", dia);
        OnStage.theActorInTheSpotlight().attemptsTo(
                SeleccionarDia.diaCalendario(dia)
        );
    }


    // Escenario: Modificar la seleccion de fecha al mismo mes
    @Cuando("^el usuario modifica la seleccion al dia (\\d+) del mismo mes$")
    public void elUsuarioModificaLaSeleccionAlDiaDelMismoMes(int diaModificado) {
        OnStage.theActorInTheSpotlight().remember("diaSeleccionado", diaModificado);
        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirCalendario.abrir(),
                SeleccionarDia.diaCalendario(diaModificado)
        );

    }

    @Entonces("^la fecha deberia reflejarse correctamente en el campo de entrada$")
    public void laFechaDeberiaReflejarseCorrectamenteEnElCampoDeEntrada() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(FechaCorrecta.esCorrecta(), equalTo(true))
        );
    }

}
