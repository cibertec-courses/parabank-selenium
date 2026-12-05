package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.Transpose;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElMensajeDeRegistro;
import pe.edu.cibertec.parabank.questions.ElTitulo;
import pe.edu.cibertec.parabank.questions.LosErroresDeRegistro;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class RegistroStepDefinitions {

    @When("completa el formulario de registro con los siguientes datos")
    public void completaElFormularioDeRegistro(@Transpose Cliente cliente) {
        theActorInTheSpotlight().attemptsTo(RegistrarCliente.conLosDatos(cliente));
    }

    @Then("ve el título de bienvenida con su nombre de usuario")
    public void veElTituloDeBienvenida() {
        Actor actor = theActorInTheSpotlight();
        String usuario = actor.recall(ClavesMemoria.USUARIO);

        actor.attemptsTo(
                Ensure.that(ElTitulo.deLaPagina()).isEqualTo("Welcome " + usuario)
        );
    }

    @Then("ve el mensaje de registro {string}")
    public void veElMensajeDeRegistro(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMensajeDeRegistro.mostrado()).isEqualTo(mensaje)
        );
    }

    @Then("ve el error de registro {string}")
    public void veElErrorDeRegistro(String error) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LosErroresDeRegistro.delFormulario()).contains(error)
        );
    }
}
