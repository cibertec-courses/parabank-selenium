package pe.edu.cibertec.parabank.utils;

import pe.edu.cibertec.parabank.models.Cliente;

import java.util.concurrent.ThreadLocalRandom;

public final class DatosDePrueba {

    public static String usuarioAleatorio() {
        return "alumno" + ThreadLocalRandom.current().nextInt(100_000, 1_000_000);
    }

    // Cliente válido con usuario nuevo en cada llamada (se usa en el Background de cuentas y pagos).
    public static Cliente clienteValido() {
        return new Cliente("Ana", "Torres", "Av. Arequipa 123", "Lima", "Lima", "15046",
                "987654321", "123-45-6789", usuarioAleatorio(), "Clave123", "Clave123");
    }

    private DatosDePrueba() {
    }
}
