@checkout
Feature: Proceso de compra

  Background:
    Given Andrea opens the shopping Cart application
    When she enters her email "user1@test.com" and password "password1"
    And she taps the Login button
    Then she should see the main screen of the application

  Scenario: Completar compra exitosamente
    Given que el usuario tiene productos en el carrito
    When procede al checkout
    And ingresa los datos de envio
    And confirma la compra
    Then deberia ver el mensaje de compra exitosa

  Scenario: Carrito vacio no permite checkout
    Given que el usuario tiene el carrito vacio
    Then deberia ver mensaje de carrito vacio

  Scenario: No se puede completar la compra sin direccion de envio
    Given que el usuario tiene productos en el carrito
    When procede al checkout
    And intenta confirmar la compra sin ingresar direccion de envio
    Then deberia ver un mensaje de error de direccion requerida
