package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.MENSAJE_RESULTADO;

public class ElMensajeDePago {

    public static Question<String> mostrado() {
        return Question.about("el mensaje del pago")
                .answeredBy(actor -> MENSAJE_RESULTADO.resolveFor(actor).waitUntilVisible().getText());
    }

    private ElMensajeDePago() {
    }
}
