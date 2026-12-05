package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.util.Collection;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.ERRORES;

public class LosErroresDeRegistro {

    public static Question<Collection<String>> delFormulario() {
        return Question.about("los errores del formulario de registro")
                .answeredBy(actor -> {
                    ERRORES.resolveFor(actor).waitUntilVisible();
                    return Text.ofEach(ERRORES).answeredBy(actor);
                });
    }

    private LosErroresDeRegistro() {
    }
}
