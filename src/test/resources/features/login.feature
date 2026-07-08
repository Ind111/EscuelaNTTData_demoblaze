Feature: Autenticacion de Usuarios

  @Login
  Scenario Outline: Iniciar sesion
    Given el usuario esta en la pagina de inicio
    When se loguea con su nombre de usuario "<username>" y contrasenia "<password>"
    Then se realiza el registro de manera exitosa

    Examples:
      | username    | password |
      | ind123456 | prueba123456  |