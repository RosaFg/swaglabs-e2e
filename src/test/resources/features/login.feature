# language: es
Característica: Inicio de sesión en Swag Labs

  Antecedentes:
    Dado que el usuario está en la pantalla de login

  @e2e @login
  Esquema del escenario: Validaciones de login con datos inválidos
    Cuando inicia sesión con usuario "<usuario>" y contraseña "<clave>"
    Entonces debería ver el error "<mensaje>"

    Ejemplos:
      | usuario       | clave        | mensaje                                                      |
      |               | secret_sauce | Username is required                                         |
      | standard_user |              | Password is required                                         |
      | standard_user | mala_clave   | Username and password do not match any user in this service. |

  @e2e @login
  Escenario: Cerrar sesión desde el menú
    Cuando inicia sesión con usuario "standard_user" y contraseña "secret_sauce"
    Y cierra sesión desde el menú
    Entonces debería volver a la pantalla de login
