Feature: Login en la página demo

  Scenario: Login exitoso
    Given que estoy en la página de login
    When ingreso el usuario "tomsmith"
    And ingreso la contraseña "SuperSecretPassword!"
    And hago clic en el botón de login
    Then veo un mensaje de éxito

  Scenario: Login fallido
    Given que estoy en la página de login
    When ingreso el usuario "tomsmith"
    And ingreso la contraseña "claveMala"
    And hago clic en el botón de login
    Then veo un mensaje de error