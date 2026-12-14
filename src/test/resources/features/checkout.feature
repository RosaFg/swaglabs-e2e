# language: es
Característica: Validaciones y total del checkout en Swag Labs

  Antecedentes:
    Dado que el usuario está en la pantalla de login
    Cuando inicia sesión con usuario "standard_user" y contraseña "secret_sauce"
    Entonces debería ver el catálogo de productos
    Cuando agrega el primer producto al carrito
    Y abre el carrito
    Entonces el carrito debería tener 1 producto

  @e2e @checkout
  Esquema del escenario: Checkout con datos incompletos: <mensaje>
    Cuando procede al checkout con nombre "Ana", apellido "<apellido>" y código postal "<postal>"
    Entonces debería ver el error "<mensaje>"

    Ejemplos:
      | apellido | postal | mensaje                 |
      |          | 110111 | Last Name is required   |
      | Pérez    |        | Postal Code is required |

  @e2e @checkout
  Escenario: El resumen muestra el total con impuestos
    Cuando procede al checkout con nombre "Ana", apellido "Pérez" y código postal "110111"
    Entonces el resumen debería mostrar "Item total: $29.99"
    Y el resumen debería mostrar "Tax: $2.40"
    Y el resumen debería mostrar "Total: $32.39"

  @e2e @carrito
  Escenario: Seguir comprando conserva el carrito
    Cuando elige seguir comprando
    Entonces debería ver el catálogo de productos
    Y el ícono del carrito debería mostrar "1"
