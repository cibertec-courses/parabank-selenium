package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.util.Collection;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.ERRORES;

public class LosErroresDePago {

    public static Question<Collection<String>> delFormulario() {
        return Question.about("los errores del formulario de pago")
                .answeredBy(actor -> {
                    ERRORES.resolveFor(actor).waitUntilVisible();
                    return Text.ofEach(ERRORES).answeredBy(actor);
                });
    }

    private LosErroresDePago() {
    }
}
