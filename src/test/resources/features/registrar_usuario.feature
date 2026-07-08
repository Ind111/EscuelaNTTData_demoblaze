Feature: Registrar usuario
    @Registrar
    Scenario Outline: Registrar un usuario
      Given el usuario esta en la pagina de inicio
      When  se registra con nu nombre de usuario "<username>" y contrasenia "<password>"
      Then se realiza el registro de manera exitosa
      Examples:
      |username     | password  |
      |usuarioqwer  | pass123   |