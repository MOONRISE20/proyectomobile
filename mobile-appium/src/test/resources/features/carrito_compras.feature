@CarritoCompras
Feature: Validación del carrito de compras
  Automatización móvil para validar la funcionalidad del carrito de compras

  @CP1_validar_carrito
  Scenario: Validar carrito con Sauce Labs Backpack
    Given estoy en la aplicación de SauceLabs
    And valido que se agreguen correctamente los productos en la galeria
    When agrego 1 unidades del siguiente producto "Sauce Labs Backpack"
    Then valido el carrito de compra se actualice correctamente

  @CP2_validar_carrito
  Scenario: Validar carrito con Sauce Labs Bolt T-Shirt
    Given estoy en la aplicación de SauceLabs
    And valido que se agreguen correctamente los productos en la galeria
    When agrego 1 unidades del siguiente producto "Sauce Labs Bolt T-Shirt"
    Then valido el carrito de compra se actualice correctamente

  @CP3_validar_carrito
  Scenario Outline: Validar carrito con múltiples productos
    Given estoy en la aplicación de SauceLabs
    And valido que se agreguen correctamente los productos en la galeria
    When agrego <unidades> unidades del siguiente producto "<producto>"
    Then valido el carrito de compra se actualice correctamente

    Examples:
      | producto                | unidades |
      | Sauce Labs Backpack     | 1        |
      | Sauce Labs Bolt T-Shirt | 1        |
      | Sauce Labs Bike Light   | 2        |