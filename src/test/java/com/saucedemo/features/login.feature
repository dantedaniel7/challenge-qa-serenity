Feature: Flujo de Compras HP

  Scenario Outline: Realizar login exitoso
    Given el usuario se logea con "<usuario>" y "<password>"
    When el usuario agrega dos productos al carrito
    And procede a visualizar el carrito
    And completa el formulario de compra con "<nombre>", "<apellido>" y "<codigoPostal>"
    Then el mensaje de compra exitosa debe ser "<mensajeEsperado>"

    Examples:
      |usuario      |password    | nombre | apellido    | codigoPostal| mensajeEsperado        |
      |standard_user|secret_sauce| Michael | Soriano | 240203       |THANK YOU FOR YOUR ORDER|