package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ResultadoDeOperacion {

    // "Account Opened!" (openaccount.htm) o "Transfer Complete!" (transfer.htm): cada página solo tiene uno.
    public static final Target TITULO = Target.the("título del resultado de la operación")
            .located(By.cssSelector("#openAccountResult h1.title, #showResult h1.title"));

    private ResultadoDeOperacion() {
    }
}
