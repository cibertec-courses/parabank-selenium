package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.NUMEROS_DE_CUENTA;

public class ElNumeroDeCuenta {

    /** Primera cuenta del resumen: la cuenta que ParaBank crea al registrar al cliente. */
    public static Question<String> principal() {
        return Question.about("el número de la cuenta principal")
                .answeredBy(actor -> NUMEROS_DE_CUENTA.resolveAllFor(actor).get(0).getText());
    }

    private ElNumeroDeCuenta() {
    }
}
