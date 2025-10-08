@list_apk_info
Feature: Validar carrito de compras en la app SauceLabs

  @CP1_list_apk_info
  Scenario Outline: Agregar producto al carrito
    Given estoy en la aplicación de SauceLabs
    And valido que carguen correctamente los productos en la galería
    When agrego <UNIDADES> del siguiente producto "<PRODUCTO>"
    Then valido el carrito de compra actualice correctamente

    Examples:
      | PRODUCTO                   | UNIDADES |
      | Sauce Labs Backpack        |    1     |
      | Sauce Labs Bolt T-Shirt    |    1     |
      | Sauce Labs Fleece Jacket   |    2     |
