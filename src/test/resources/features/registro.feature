# Pregunta 1: Registro de clientes
#
# El valor "aleatorio" en la fila "usuario" se convierte en DatosDePrueba.usuarioAleatorio()
# dentro del @DataTableType de ParameterDefinitions.

@registro
Feature: Registro de nuevos clientes de ParaBank
  Como cliente nuevo
  Quiero registrarme desde la página principal
  Para acceder a la banca en línea

  Background:
    Given que Ana está en la página principal de ParaBank
    When elige la opción de registrarse

  @smoke @regresion
  Scenario: Registro exitoso de un cliente nuevo
    When completa el formulario de registro con los siguientes datos
      | nombre       | Ana          |
      | apellido     | Torres       |
      | direccion    | Av. Arequipa 123 |
      | ciudad       | Lima         |
      | estado       | Lima         |
      | codigoPostal | 15046        |
      | telefono     | 987654321    |
      | ssn          | 123-45-6789  |
      | usuario      | aleatorio    |
      | clave        | Clave123     |
      | confirmacion | Clave123     |
    Then ve el título de bienvenida con su nombre de usuario
    And ve el mensaje de registro "Your account was created successfully. You are now logged in."

  @validaciones
  Scenario Outline: Validaciones del formulario de registro - <validacion>
    When completa el formulario de registro con los siguientes datos
      | nombre       | <nombre>       |
      | apellido     | Torres         |
      | direccion    | Av. Arequipa 123 |
      | ciudad       | Lima           |
      | estado       | Lima           |
      | codigoPostal | 15046          |
      | telefono     | 987654321      |
      | ssn          | <ssn>          |
      | usuario      | aleatorio      |
      | clave        | Clave123       |
      | confirmacion | <confirmacion> |
    Then ve el error de registro "<error>"

    Examples:
      | validacion                      | nombre | ssn         | confirmacion | error                               |
      | nombre vacío                    |        | 123-45-6789 | Clave123     | First name is required.             |
      | SSN vacío                       | Ana    |             | Clave123     | Social Security Number is required. |
      | confirmación de clave distinta  | Ana    | 123-45-6789 | Otra456      | Passwords did not match.            |
