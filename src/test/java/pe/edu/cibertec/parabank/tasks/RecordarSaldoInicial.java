package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import pe.edu.cibertec.parabank.questions.ElSaldoDeCuenta;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RecordarSaldoInicial {

    public static RecordarSaldoInicial.Paso deLaNuevaCuenta() {
        return instrumented(RecordarSaldoInicial.Paso.class);
    }

    public static class Paso implements Task {
        @Override
        @Step("{0} guarda en su memoria el saldo inicial de la nueva cuenta")
        public <T extends Actor> void performAs(T actor) {
            String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);
            actor.attemptsTo(ConsultarResumenDeCuentas.enElMenu());
            actor.remember(ClavesMemoria.SALDO_INICIAL, actor.asksFor(ElSaldoDeCuenta.de(nuevaCuenta)));
        }
    }

    private RecordarSaldoInicial() {
    }
}
