package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaTransferencias {

    public static final Target MONTO = Target.the("campo monto")
            .located(By.cssSelector("#showForm input#amount"));
    public static final Target CUENTA_DE_ORIGEN = Target.the("selector de cuenta de origen")
            .located(By.cssSelector("#showForm select#fromAccountId"));
    public static final Target CUENTA_DE_DESTINO = Target.the("selector de cuenta de destino")
            .located(By.cssSelector("#showForm select#toAccountId"));
    public static final Target OPCION_DE_ORIGEN = Target.the("cuenta de origen {0}")
            .locatedBy("//select[@id='fromAccountId']/option[@value='{0}']");
    public static final Target OPCION_DE_DESTINO = Target.the("cuenta de destino {0}")
            .locatedBy("//select[@id='toAccountId']/option[@value='{0}']");
    public static final Target BOTON_TRANSFERIR = Target.the("botón Transfer")
            .located(By.cssSelector("#transferForm input.button"));

    public static final Target CONFIRMACION = Target.the("confirmación de la transferencia")
            .locatedBy("//div[@id='showResult']/p[1]");

    private PaginaTransferencias() {
    }
}
