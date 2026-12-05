package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaAperturaCuenta.NUEVA_CUENTA;

public class ElNumeroDeLaNuevaCuenta {

    public static Question<String> generado() {
        return Question.about("el número de la nueva cuenta")
                .answeredBy(actor -> NUEVA_CUENTA.resolveFor(actor).waitUntilVisible().getText());
    }

    private ElNumeroDeLaNuevaCuenta() {
    }
}
