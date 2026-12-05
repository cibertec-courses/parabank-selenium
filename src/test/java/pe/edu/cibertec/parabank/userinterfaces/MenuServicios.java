package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MenuServicios {

    public static final Target ABRIR_CUENTA = Target.the("opción Open New Account")
            .located(By.cssSelector("#leftPanel a[href='openaccount.htm']"));
    public static final Target RESUMEN_CUENTAS = Target.the("opción Accounts Overview")
            .located(By.cssSelector("#leftPanel a[href='overview.htm']"));
    public static final Target TRANSFERIR_FONDOS = Target.the("opción Transfer Funds")
            .located(By.cssSelector("#leftPanel a[href='transfer.htm']"));
    public static final Target PAGO_DE_SERVICIOS = Target.the("opción Bill Pay")
            .located(By.cssSelector("#leftPanel a[href='billpay.htm']"));

    private MenuServicios() {
    }
}
