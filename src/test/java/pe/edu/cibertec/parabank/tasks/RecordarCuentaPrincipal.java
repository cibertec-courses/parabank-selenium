package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import pe.edu.cibertec.parabank.questions.ElNumeroDeCuenta;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RecordarCuentaPrincipal implements Task {

    public static RecordarCuentaPrincipal delResumen() {
        return instrumented(RecordarCuentaPrincipal.class);
    }

    @Override
    @Step("{0} guarda en su memoria el número de su cuenta principal")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(ConsultarResumenDeCuentas.enElMenu());
        actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, actor.asksFor(ElNumeroDeCuenta.principal()));
    }
}
