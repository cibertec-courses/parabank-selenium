package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.questions.ElNumeroDeLaNuevaCuenta;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.MenuServicios.ABRIR_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaAperturaCuenta.*;

public class AbrirCuenta implements Task {

    private final String tipo;

    public AbrirCuenta(String tipo) {
        this.tipo = tipo;
    }

    public static AbrirCuenta deTipo(String tipo) {
        return instrumented(AbrirCuenta.class, tipo);
    }

    @Override
    @Step("{0} abre una nueva cuenta de tipo #tipo desde su cuenta principal")
    public <T extends Actor> void performAs(T actor) {
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        actor.attemptsTo(
                Click.on(ABRIR_CUENTA),
                WaitUntil.the(TIPO_DE_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                SelectFromOptions.byVisibleText(tipo).from(TIPO_DE_CUENTA),
                // Las cuentas de origen se cargan por AJAX: se espera la opción de la cuenta principal.
                WaitUntil.the(OPCION_DE_ORIGEN.of(cuentaPrincipal), isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                SelectFromOptions.byValue(cuentaPrincipal).from(CUENTA_DE_ORIGEN),
                Click.on(BOTON_ABRIR),
                WaitUntil.the(NUEVA_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );

        actor.remember(ClavesMemoria.NUEVA_CUENTA, actor.asksFor(ElNumeroDeLaNuevaCuenta.generado()));
    }
}
