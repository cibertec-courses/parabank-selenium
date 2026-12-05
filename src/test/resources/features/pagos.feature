# Pregunta 3: Pago de servicios (Bill Pay)
#
# Los campos de Bill Pay generan ids dinámicos; los Target usan el atributo name (ver PaginaPagoServicios).
# Los datos del beneficiario (cuenta 54321) son ficticios; la cuenta de origen es siempre la cuenta
# principal del cliente registrado en el Background.

@pagos
Feature: Pago de servicios con Bill Pay

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @regresion
  Scenario Outline: Pago exitoso a <beneficiario>
    When paga un servicio al siguiente beneficiario
      | nombre             | <beneficiario>        |
      | direccion          | Av. Javier Prado 456  |
      | ciudad             | Lima                  |
      | estado             | Lima                  |
      | codigoPostal       | 15036                 |
      | telefono           | 014567890             |
      | cuenta             | 54321                 |
      | confirmacionCuenta | 54321                 |
      | monto              | <monto>               |
    Then ve el título del pago "Bill Payment Complete"
    And ve que el pago a "<beneficiario>" por "<monto>" desde su cuenta principal fue exitoso

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones
  Scenario: Las cuentas del beneficiario no coinciden
    When paga un servicio al siguiente beneficiario
      | nombre             | Luz del Sur           |
      | direccion          | Av. Javier Prado 456  |
      | ciudad             | Lima                  |
      | estado             | Lima                  |
      | codigoPostal       | 15036                 |
      | telefono           | 014567890             |
      | cuenta             | 54321                 |
      | confirmacionCuenta | 98765                 |
      | monto              | 30                    |
    Then ve el error de pago "The account numbers do not match."
