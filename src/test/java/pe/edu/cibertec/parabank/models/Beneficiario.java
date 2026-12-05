package pe.edu.cibertec.parabank.models;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static java.util.Objects.requireNonNullElse;

public record Beneficiario(String nombre, String direccion, String ciudad, String estado,
                           String codigoPostal, String telefono,
                           String cuenta, String confirmacionCuenta, BigDecimal monto) {

    public Beneficiario {
        nombre = requireNonNullElse(nombre, "");
        direccion = requireNonNullElse(direccion, "");
        ciudad = requireNonNullElse(ciudad, "");
        estado = requireNonNullElse(estado, "");
        codigoPostal = requireNonNullElse(codigoPostal, "");
        telefono = requireNonNullElse(telefono, "");
        cuenta = requireNonNullElse(cuenta, "");
        confirmacionCuenta = requireNonNullElse(confirmacionCuenta, "");
        monto = requireNonNullElse(monto, BigDecimal.ZERO);
    }

    /** Monto con dos decimales, tal como lo muestra ParaBank (por ejemplo 45.00). */
    public String montoConDosDecimales() {
        return monto.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }
}
