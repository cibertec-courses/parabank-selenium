package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.MenuServicios.TRANSFERIR_FONDOS;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencias.*;
import static pe.edu.cibertec.parabank.userinterfaces.ResultadoDeOperacion.TITULO;

public class TransferirFondos implements Task {

    private final String monto;

    public TransferirFondos(String monto) {
        this.monto = monto;
    }

    public static TransferirFondos deLaCuentaPrincipalALaNueva(String monto) {
        return instrumented(TransferirFondos.class, monto);
    }

    @Override
    @Step("{0} transfiere #monto dólares de su cuenta principal a la nueva cuenta")
    public <T extends Actor> void performAs(T actor) {
        String origen = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String destino = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.attemptsTo(
                Click.on(TRANSFERIR_FONDOS),
                WaitUntil.the(MONTO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Enter.theValue(monto).into(MONTO),
                // Ambos selectores se llenan por AJAX: se espera que existan las dos opciones.
                WaitUntil.the(OPCION_DE_ORIGEN.of(origen), isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                WaitUntil.the(OPCION_DE_DESTINO.of(destino), isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                SelectFromOptions.byValue(origen).from(CUENTA_DE_ORIGEN),
                SelectFromOptions.byValue(destino).from(CUENTA_DE_DESTINO),
                Click.on(BOTON_TRANSFERIR),
                WaitUntil.the(TITULO, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }
}
