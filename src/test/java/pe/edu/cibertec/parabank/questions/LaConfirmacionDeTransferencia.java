package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencias.CONFIRMACION;

public class LaConfirmacionDeTransferencia {

    public static Question<String> mostrada() {
        return Question.about("la confirmación de la transferencia")
                .answeredBy(actor -> CONFIRMACION.resolveFor(actor).waitUntilVisible().getText());
    }

    private LaConfirmacionDeTransferencia() {
    }
}
