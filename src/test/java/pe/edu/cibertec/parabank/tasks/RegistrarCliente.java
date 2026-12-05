package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static pe.edu.cibertec.parabank.interactions.EscribirSiHayValor.en;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

public class RegistrarCliente implements Task {

    private static final Logger LOG = LoggerFactory.getLogger(RegistrarCliente.class);

    private final Cliente cliente;

    public RegistrarCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public static RegistrarCliente conLosDatos(Cliente cliente) {
        return instrumented(RegistrarCliente.class, cliente);
    }

    @Override
    @Step("{0} completa el formulario de registro con el usuario #cliente.usuario")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                en(NOMBRE, cliente.nombre()),
                en(APELLIDO, cliente.apellido()),
                en(DIRECCION, cliente.direccion()),
                en(CIUDAD, cliente.ciudad()),
                en(ESTADO, cliente.estado()),
                en(CODIGO_POSTAL, cliente.codigoPostal()),
                en(TELEFONO, cliente.telefono()),
                en(SSN, cliente.ssn()),
                en(USUARIO, cliente.usuario()),
                en(CLAVE, cliente.clave()),
                en(CONFIRMACION, cliente.confirmacion()),
                Click.on(BOTON_REGISTRAR)
        );

        actor.remember(ClavesMemoria.USUARIO, cliente.usuario());
        LOG.info("Usuario generado para {}: {}", actor.getName(), cliente.usuario());
    }
}
