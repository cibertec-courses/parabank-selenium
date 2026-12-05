package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.MenuServicios.RESUMEN_CUENTAS;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.NUMEROS_DE_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.TITULO;

public class ConsultarResumenDeCuentas {

    public static Performable enElMenu() {
        return Task.where("{0} consulta Accounts Overview",
                WaitUntil.the(RESUMEN_CUENTAS, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Click.on(RESUMEN_CUENTAS),
                WaitUntil.the(TITULO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                WaitUntil.the(NUMEROS_DE_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    private ConsultarResumenDeCuentas() {
    }
}
