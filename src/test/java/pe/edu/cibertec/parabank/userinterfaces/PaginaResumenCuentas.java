package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaResumenCuentas {

    public static final Target TITULO = Target.the("título Accounts Overview")
            .located(By.cssSelector("#showOverview h1.title"));
    public static final Target NUMEROS_DE_CUENTA = Target.the("números de cuenta del resumen")
            .located(By.cssSelector("#accountTable tbody tr td:first-child a"));
    public static final Target SALDO_DE_LA_CUENTA = Target.the("saldo de la cuenta {0}")
            .locatedBy("//table[@id='accountTable']//a[normalize-space()='{0}']/ancestor::tr/td[2]");

    private PaginaResumenCuentas() {
    }
}
