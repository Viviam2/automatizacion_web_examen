Feature: Login de la tienda online My Store

  @login
  Scenario Outline: Iniciar sesion en el login
    Given que estoy en la pagina principal de la tienda
    When ingreso mi usuario "<usuario>" y mi contraseña "<contraseña>"
    And hago clic al boton iniciar sesion
    Then me debo autenticar "<respuesta>"

    Examples:
    |        usuario        |  contraseña  |    respuesta     |
    |hannamontana@gmail.com |Disney2hanna. |  usuario exitoso |
    |   prueba@gmail.com    |   P123456.   | usuario invalido |
