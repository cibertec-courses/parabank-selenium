package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.ResultadoDeOperacion.TITULO;

public class ElMensajeDeLaOperacion {

    public static Question<String> mostrado() {
        return Question.about("el mensaje del resultado de la operación")
                .answeredBy(actor -> TITULO.resolveFor(actor).waitUntilVisible().getText());
    }

    private ElMensajeDeLaOperacion() {
    }
}
