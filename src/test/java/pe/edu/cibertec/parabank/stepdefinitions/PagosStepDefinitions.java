package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.Transpose;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.questions.ElMensajeDePago;
import pe.edu.cibertec.parabank.questions.ElTituloDelPago;
import pe.edu.cibertec.parabank.questions.LosErroresDePago;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.Dinero;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PagosStepDefinitions {

    @When("paga un servicio al siguiente beneficiario")
    public void pagaUnServicio(@Transpose Beneficiario beneficiario) {
        theActorInTheSpotlight().attemptsTo(PagarServicio.aBeneficiario(beneficiario));
    }

    @Then("ve el título del pago {string}")
    public void veElTituloDelPago(String titulo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTituloDelPago.mostrado()).isEqualTo(titulo)
        );
    }

    @Then("ve que el pago a {string} por {string} desde su cuenta principal fue exitoso")
    public void veElMensajeDelPago(String beneficiario, String monto) {
        Actor actor = theActorInTheSpotlight();
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        BigDecimal montoConDosDecimales = Dinero.aMonto(monto);

        actor.attemptsTo(
                Ensure.that(ElMensajeDePago.mostrado()).isEqualTo(
                        "Bill Payment to " + beneficiario + " in the amount of $" + montoConDosDecimales.toPlainString()
                                + " from account " + cuentaPrincipal + " was successful.")
        );
    }

    @Then("ve el error de pago {string}")
    public void veElErrorDePago(String error) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LosErroresDePago.delFormulario()).contains(error)
        );
    }
}
