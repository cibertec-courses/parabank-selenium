package pe.edu.cibertec.parabank.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Dinero {

    /** Convierte textos como "$1,234.50" o "-$5.00" en BigDecimal con dos decimales. */
    public static BigDecimal aMonto(String texto) {
        String limpio = texto.replace("$", "").replace(",", "").trim();
        return new BigDecimal(limpio).setScale(2, RoundingMode.HALF_UP);
    }

    private Dinero() {
    }
}
