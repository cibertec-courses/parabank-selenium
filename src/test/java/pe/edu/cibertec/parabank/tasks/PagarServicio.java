package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.interactions.EscribirSiHayValor.en;
import static pe.edu.cibertec.parabank.userinterfaces.MenuServicios.PAGO_DE_SERVICIOS;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.*;

public class PagarServicio implements Task {

    private final Beneficiario beneficiario;

    public PagarServicio(Beneficiario beneficiario) {
        this.beneficiario = beneficiario;
    }

    public static PagarServicio aBeneficiario(Beneficiario beneficiario) {
        return instrumented(PagarServicio.class, beneficiario);
    }

    @Override
    @Step("{0} paga un servicio al beneficiario: #beneficiario")
    public <T extends Actor> void performAs(T actor) {
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        actor.attemptsTo(
                Click.on(PAGO_DE_SERVICIOS),
                WaitUntil.the(NOMBRE, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                en(NOMBRE, beneficiario.nombre()),
                en(DIRECCION, beneficiario.direccion()),
                en(CIUDAD, beneficiario.ciudad()),
                en(ESTADO, beneficiario.estado()),
                en(CODIGO_POSTAL, beneficiario.codigoPostal()),
                en(TELEFONO, beneficiario.telefono()),
                en(CUENTA, beneficiario.cuenta()),
                en(CONFIRMACION_CUENTA, beneficiario.confirmacionCuenta()),
                en(MONTO, beneficiario.monto().toPlainString()),
                WaitUntil.the(OPCION_DE_ORIGEN.of(cuentaPrincipal), isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                SelectFromOptions.byValue(cuentaPrincipal).from(CUENTA_DE_ORIGEN),
                Click.on(BOTON_ENVIAR)
        );
    }
}
