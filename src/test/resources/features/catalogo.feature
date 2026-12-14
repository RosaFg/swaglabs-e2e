# language: es
Característica: Catálogo de productos en Swag Labs

  Antecedentes:
    Dado que el usuario está en la pantalla de login
    Cuando inicia sesión con usuario "standard_user" y contraseña "secret_sauce"
    Entonces debería ver el catálogo de productos

  @e2e @catalogo
  Esquema del escenario: Ordenar los productos por <orden>
    Cuando ordena los productos por "<orden>"
    Entonces el primer producto debería ser "<producto>" con precio "<precio>"

    Ejemplos:
      | orden               | producto                          | precio |
      | Name (Z to A)       | Test.allTheThings() T-Shirt (Red) | $15.99 |
      | Price (low to high) | Sauce Labs Onesie                 | $7.99  |
      | Price (high to low) | Sauce Labs Fleece Jacket          | $49.99 |

  @e2e @catalogo
  Escenario: Ver el detalle de un producto y volver al catálogo
    Cuando abre el detalle del producto "Sauce Labs Backpack"
    Entonces el detalle debería mostrar "Sauce Labs Backpack" con precio "$29.99"
    Cuando vuelve al catálogo desde el detalle
    Entonces debería ver el catálogo de productos
