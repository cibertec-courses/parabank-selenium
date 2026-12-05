package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.questions.ElMensajeDeLaOperacion;
import pe.edu.cibertec.parabank.questions.ElSaldoDeCuenta;
import pe.edu.cibertec.parabank.questions.LaConfirmacionDeTransferencia;
import pe.edu.cibertec.parabank.tasks.*;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;
import pe.edu.cibertec.parabank.utils.Dinero;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CuentasStepDefinitions {

    // Background compartido por cuentas.feature y pagos.feature:
    // registra un cliente nuevo (misma Task de la Pregunta 1) y guarda su cuenta principal.
    @Given("que {actor} es un cliente registrado en ParaBank")
    public void esUnClienteRegistrado(Actor actor) {
        actor.wasAbleTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                RegistrarCliente.conLosDatos(DatosDePrueba.clienteValido()),
                RecordarCuentaPrincipal.delResumen()
        );
    }

    @When("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuenta(String tipo) {
        theActorInTheSpotlight().attemptsTo(AbrirCuenta.deTipo(tipo));
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMensajeDeLaOperacion.mostrado()).isEqualTo(mensaje)
        );
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiere(String monto) {
        theActorInTheSpotlight().attemptsTo(
                RecordarSaldoInicial.deLaNuevaCuenta(),
                TransferirFondos.deLaCuentaPrincipalALaNueva(monto)
        );
    }

    @Then("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void veLaConfirmacionDeLaTransferencia(String monto) {
        Actor actor = theActorInTheSpotlight();
        String origen = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String destino = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.attemptsTo(
                Ensure.that(LaConfirmacionDeTransferencia.mostrada()).isEqualTo(
                        monto + " has been transferred from account #" + origen + " to account #" + destino + ".")
        );
    }

    @Then("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void elSaldoDeberiaAumentar(String aumento) {
        Actor actor = theActorInTheSpotlight();
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);
        BigDecimal saldoInicial = actor.recall(ClavesMemoria.SALDO_INICIAL);
        BigDecimal saldoEsperado = saldoInicial.add(Dinero.aMonto(aumento));

        actor.attemptsTo(
                ConsultarResumenDeCuentas.enElMenu(),
                Ensure.that(ElSaldoDeCuenta.de(nuevaCuenta)).isEqualTo(saldoEsperado)
        );
    }
}
