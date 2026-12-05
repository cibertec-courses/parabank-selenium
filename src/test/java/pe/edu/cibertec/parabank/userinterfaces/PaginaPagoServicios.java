package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Los campos de Bill Pay no tienen id estable (el teléfono lo genera como UUID),
 * por eso todos se ubican por el atributo name.
 */
public class PaginaPagoServicios {

    public static final Target NOMBRE = Target.the("campo nombre del beneficiario")
            .located(By.cssSelector("#billpayForm input[name='payee.name']"));
    public static final Target DIRECCION = Target.the("campo dirección")
            .located(By.cssSelector("#billpayForm input[name='payee.address.street']"));
    public static final Target CIUDAD = Target.the("campo ciudad")
            .located(By.cssSelector("#billpayForm input[name='payee.address.city']"));
    public static final Target ESTADO = Target.the("campo estado")
            .located(By.cssSelector("#billpayForm input[name='payee.address.state']"));
    public static final Target CODIGO_POSTAL = Target.the("campo código postal")
            .located(By.cssSelector("#billpayForm input[name='payee.address.zipCode']"));
    public static final Target TELEFONO = Target.the("campo teléfono")
            .located(By.cssSelector("#billpayForm input[name='payee.phoneNumber']"));
    public static final Target CUENTA = Target.the("campo Account #")
            .located(By.cssSelector("#billpayForm input[name='payee.accountNumber']"));
    public static final Target CONFIRMACION_CUENTA = Target.the("campo Verify Account #")
            .located(By.cssSelector("#billpayForm input[name='verifyAccount']"));
    public static final Target MONTO = Target.the("campo monto")
            .located(By.cssSelector("#billpayForm input[name='amount']"));
    public static final Target CUENTA_DE_ORIGEN = Target.the("selector de cuenta de origen")
            .located(By.cssSelector("#billpayForm select[name='fromAccountId']"));
    public static final Target OPCION_DE_ORIGEN = Target.the("cuenta de origen {0}")
            .locatedBy("//select[@name='fromAccountId']/option[@value='{0}']");
    public static final Target BOTON_ENVIAR = Target.the("botón Send Payment")
            .located(By.cssSelector("#billpayForm input[value='Send Payment']"));

    // Los mensajes de validación existen siempre pero ocultos (display:none): se toman solo los visibles.
    public static final Target ERRORES = Target.the("mensajes de error del pago")
            .locatedBy("//div[@id='billpayForm']//span[@class='error'][not(contains(@style,'display:none'))]");

    public static final Target TITULO_RESULTADO = Target.the("título del pago")
            .located(By.cssSelector("#billpayResult h1.title"));
    public static final Target MENSAJE_RESULTADO = Target.the("mensaje del pago")
            .locatedBy("//div[@id='billpayResult']/p[1]");

    private PaginaPagoServicios() {
    }
}
