package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import io.cucumber.java.DataTableType;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.math.BigDecimal;
import java.util.Map;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }

    private static final String USUARIO_ALEATORIO = "aleatorio";

    // Tabla vertical del formulario de registro -> Cliente.
    // El valor "aleatorio" en la fila "usuario" se reemplaza por DatosDePrueba.usuarioAleatorio().
    // Las celdas vacías llegan como null y el record Cliente las normaliza a "".
    @DataTableType
    public Cliente cliente(Map<String, String> fila) {
        String usuario = fila.get("usuario");
        if (usuario != null && USUARIO_ALEATORIO.equalsIgnoreCase(usuario.trim())) {
            usuario = DatosDePrueba.usuarioAleatorio();
        }
        return new Cliente(
                fila.get("nombre"),
                fila.get("apellido"),
                fila.get("direccion"),
                fila.get("ciudad"),
                fila.get("estado"),
                fila.get("codigoPostal"),
                fila.get("telefono"),
                fila.get("ssn"),
                usuario,
                fila.get("clave"),
                fila.get("confirmacion")
        );
    }

    // Tabla vertical de Bill Pay -> Beneficiario. El monto se convierte a BigDecimal.
    @DataTableType
    public Beneficiario beneficiario(Map<String, String> fila) {
        String monto = fila.get("monto");
        return new Beneficiario(
                fila.get("nombre"),
                fila.get("direccion"),
                fila.get("ciudad"),
                fila.get("estado"),
                fila.get("codigoPostal"),
                fila.get("telefono"),
                fila.get("cuenta"),
                fila.get("confirmacionCuenta"),
                monto == null || monto.isBlank() ? null : new BigDecimal(monto.trim())
        );
    }
}
