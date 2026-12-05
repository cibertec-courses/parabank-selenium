package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.TITULO_RESULTADO;

public class ElTituloDelPago {

    public static Question<String> mostrado() {
        return Question.about("el título del pago")
                .answeredBy(actor -> TITULO_RESULTADO.resolveFor(actor).waitUntilVisible().getText());
    }

    private ElTituloDelPago() {
    }
}
