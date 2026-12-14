# language: es
Característica: Compra end to end en Swag Labs
  Como cliente de Swag Labs
  Quiero comprar un producto desde la app
  Para recibir la confirmación de mi pedido

  @e2e
  Escenario: Compra exitosa de un producto
    Dado que el usuario está en la pantalla de login
    Cuando inicia sesión con usuario "standard_user" y contraseña "secret_sauce"
    Entonces debería ver el catálogo de productos
    Cuando agrega el primer producto al carrito
    Y abre el carrito
    Entonces el carrito debería tener 1 producto
    Cuando procede al checkout con nombre "Ana", apellido "Pérez" y código postal "110111"
    Y finaliza la compra
    Entonces debería ver el mensaje "THANK YOU FOR YOU ORDER"

  @e2e @negativo
  Escenario: Usuario bloqueado no puede iniciar sesión
    Dado que el usuario está en la pantalla de login
    Cuando inicia sesión con usuario "locked_out_user" y contraseña "secret_sauce"
    Entonces debería ver el error "Sorry, this user has been locked out."
