# Examen T2 – Pruebas de Software (Cibertec)

- **Estudiante:** Alejandro Horna Quezada
- **Curso:** 12424 – Pruebas de Software
- **Evaluación:** Segunda evaluación T2 (preguntas 1, 2 y 3)
- **Aplicación:** <https://parabank.parasoft.com/parabank>
- **Stack:** Java 21, Selenium WebDriver, Serenity BDD 5.4.2 (Screenplay), Cucumber 8.0.4, JUnit Platform, Maven

## Preguntas implementadas

| Pregunta | Feature | Etiqueta | Escenarios |
|---|---|---|---|
| 1. Registro de clientes | `registro.feature` | `@registro` | Registro exitoso + Scenario Outline con 3 validaciones (4) |
| 2. Cuentas y transferencia | `cuentas.feature` | `@cuentas` | Abrir cuenta SAVINGS y transferir 50 USD (1) |
| 3. Bill Pay | `pagos.feature` | `@pagos` | Outline con 2 pagos + cuentas que no coinciden (3) |
| Ejemplo base | `inicio.feature` | `@inicio` | 1 |

Total: 9 escenarios.

## Cómo ejecutar

Con JDK 21 (en macOS: `export JAVA_HOME=$(/usr/libexec/java_home -v 21)`):

```bash
mvn clean verify                                   # suite completa
mvn clean verify "-Dcucumber.filter.tags=@registro"
mvn clean verify "-Dcucumber.filter.tags=@cuentas"
mvn clean verify "-Dcucumber.filter.tags=@pagos"
```

Reporte de Serenity: `target/site/serenity/index.html`

Para abrir el reporte en macOS después de ejecutar las pruebas:

```bash
open target/site/serenity/index.html
```

## Diseño (Screenplay)

- `tasks`: `RegistrarCliente` (reutilizada en las 3 preguntas), `AbrirCuenta`, `TransferirFondos`, `PagarServicio`, `ConsultarResumenDeCuentas`, `RecordarCuentaPrincipal`, `RecordarSaldoInicial`.
- `questions`: leen la interfaz real (mensajes, errores, números de cuenta, saldos como `BigDecimal`).
- `userinterfaces`: `Target` con `name`/CSS (en Bill Pay los `id` son dinámicos).
- `models`: `Cliente`, `Beneficiario`; tablas verticales con `@Transpose` y `@DataTableType` en `ParameterDefinitions`.
- Datos dinámicos: usuario con `DatosDePrueba.usuarioAleatorio()`; cuenta principal, cuenta nueva y saldo inicial se guardan con `actor.remember()` / `recall()`. No hay saldos ni cuentas de origen fijos y no se usa `Thread.sleep` (solo `WaitUntil`).
