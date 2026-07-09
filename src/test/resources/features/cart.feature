Feature: Agregar producto al Carrito de Compras

  @AddToCart
  Scenario Outline: Seleccionar y agregar un producto al carrito de compras
    Given el usuario esta en la pagina de inicio
    When selecciona el producto "<producto>"
    And agrega el "<producto>" al carrito
    Then visualiza el producto "<producto>" en el carrito

    Examples:
    |producto|
    |Iphone 6 32gb|