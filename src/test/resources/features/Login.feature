Feature: Login AcmeBank

  Scenario: Inicio de sesión exitoso
    Given que ingreso a la pagina de login
    When ingreso el usuario "admin"
    And ingreso la contraseña "12345"
    And hago clic en el boton Login
    Then se muestra el mensaje "Bienvenido, admin"

  Scenario: Inicio de sesión con credenciales incorrectas
    Given que ingreso a la pagina de login
    When ingreso el usuario "usuario"
    And ingreso la contraseña "incorrecta"
    And hago clic en el boton Login
    Then se muestra el mensaje "Credenciales inválidas"

  Scenario: Inicio de sesión con campos vacíos
    Given que ingreso a la pagina de login
    When ingreso el usuario ""
    And ingreso la contraseña ""
    And hago clic en el boton Login
    Then se muestra el mensaje "Todos los campos son obligatorios"