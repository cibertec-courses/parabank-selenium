package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaRegistro {

    public static final Target NOMBRE = Target.the("campo nombre")
            .located(By.name("customer.firstName"));
    public static final Target APELLIDO = Target.the("campo apellido")
            .located(By.name("customer.lastName"));
    public static final Target DIRECCION = Target.the("campo dirección")
            .located(By.name("customer.address.street"));
    public static final Target CIUDAD = Target.the("campo ciudad")
            .located(By.name("customer.address.city"));
    public static final Target ESTADO = Target.the("campo estado")
            .located(By.name("customer.address.state"));
    public static final Target CODIGO_POSTAL = Target.the("campo código postal")
            .located(By.name("customer.address.zipCode"));
    public static final Target TELEFONO = Target.the("campo teléfono")
            .located(By.name("customer.phoneNumber"));
    public static final Target SSN = Target.the("campo SSN")
            .located(By.name("customer.ssn"));
    public static final Target USUARIO = Target.the("campo usuario")
            .located(By.name("customer.username"));
    public static final Target CLAVE = Target.the("campo contraseña")
            .located(By.name("customer.password"));
    public static final Target CONFIRMACION = Target.the("campo confirmación de contraseña")
            .located(By.name("repeatedPassword"));
    public static final Target BOTON_REGISTRAR = Target.the("botón Register")
            .located(By.cssSelector("#customerForm input[value='Register']"));

    public static final Target ERRORES = Target.the("mensajes de error del formulario")
            .located(By.cssSelector("#customerForm span.error"));

    public static final Target MENSAJE_BIENVENIDA = Target.the("mensaje de bienvenida")
            .located(By.cssSelector("#rightPanel h1.title + p"));

    private PaginaRegistro() {
    }
}
