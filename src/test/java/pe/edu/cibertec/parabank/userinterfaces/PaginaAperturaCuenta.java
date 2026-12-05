package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaAperturaCuenta {

    public static final Target TIPO_DE_CUENTA = Target.the("selector de tipo de cuenta")
            .located(By.cssSelector("#openAccountForm select#type"));
    public static final Target CUENTA_DE_ORIGEN = Target.the("selector de cuenta de origen")
            .located(By.cssSelector("#openAccountForm select#fromAccountId"));
    public static final Target OPCION_DE_ORIGEN = Target.the("cuenta de origen {0}")
            .locatedBy("//select[@id='fromAccountId']/option[@value='{0}']");
    public static final Target BOTON_ABRIR = Target.the("botón Open New Account")
            .located(By.cssSelector("#openAccountForm input.button"));

    public static final Target NUEVA_CUENTA = Target.the("número de la nueva cuenta")
            .located(By.cssSelector("#openAccountResult a#newAccountId"));

    private PaginaAperturaCuenta() {
    }
}
