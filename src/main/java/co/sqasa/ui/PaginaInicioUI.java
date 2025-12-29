package co.sqasa.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaInicioUI {

    public static final Target IFRAME_CALENDARIO = Target.the("Iframe del calendario")
            .located(By.className("demo-frame"));

    public static final Target INPUT_FECHA = Target.the("Input para ingresar la fecha")
            .located(By.id("datepicker"));

    public static final Target BTN_MES_PREVIO = Target.the("Boton para ir al mes previo")
            .located(By.xpath("//a[@data-handler='prev']"));

    public static final Target BTN_MES_SIGUIENTE = Target.the("Boton para ir al mes siguiente")
            .located(By.xpath("//a[@data-handler='next']"));

    public static final Target BTN_DIA = Target.the("Boton para seleccionar el dia {0}")
            .locatedBy("//a[@data-date='{0}']");
}
