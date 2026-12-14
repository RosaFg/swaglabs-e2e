# language: es
Característica: Carrito y checkout en Swag Labs

  Antecedentes:
    Dado que el usuario está en la pantalla de login
    Cuando inicia sesión con usuario "standard_user" y contraseña "secret_sauce"
    Entonces debería ver el catálogo de productos

  @e2e @carrito
  Escenario: Agregar dos productos y verlos en el carrito
    Cuando agrega los primeros 2 productos al carrito
    Entonces el ícono del carrito debería mostrar "2"
    Cuando abre el carrito
    Entonces el carrito debería tener 2 productos

  @e2e @carrito
  Escenario: Quitar un producto desde el carrito
    Cuando agrega el primer producto al carrito
    Y abre el carrito
    Y quita el producto del carrito
    Entonces el carrito debería quedar vacío

  @e2e @checkout
  Escenario: Checkout sin nombre muestra error
    Cuando agrega el primer producto al carrito
    Y abre el carrito
    Y procede al checkout con nombre "", apellido "Pérez" y código postal "110111"
    Entonces debería ver el error "First Name is required"
