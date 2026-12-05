package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.parabank.utils.Dinero;

import java.math.BigDecimal;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.SALDO_DE_LA_CUENTA;

public class ElSaldoDeCuenta {

    public static Question<BigDecimal> de(String numeroDeCuenta) {
        return Question.about("el saldo de la cuenta " + numeroDeCuenta)
                .answeredBy(actor -> Dinero.aMonto(
                        SALDO_DE_LA_CUENTA.of(numeroDeCuenta).resolveFor(actor).waitUntilVisible().getText()));
    }

    private ElSaldoDeCuenta() {
    }
}
