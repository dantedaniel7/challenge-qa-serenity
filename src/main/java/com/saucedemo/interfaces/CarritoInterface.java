package com.saucedemo.interfaces;

import net.serenitybdd.screenplay.targets.Target;

public class CarritoInterface {

    public static final Target PRIMER_PRODUCTO = Target.the("Primer producto").locatedBy("#add-to-cart-sauce-labs-backpack");
    public static final Target SEGUNDO_PRODUCTO = Target.the("Segundo producto").locatedBy("#add-to-cart-sauce-labs-bike-light");
    public static final Target BOTON_CARRITO = Target.the("Botón para ir al carrito").locatedBy(".shopping_cart_link");
    public static final Target BOTON_CHECKOUT = Target.the("Botón de Checkout").locatedBy("#checkout");

    public static final Target NOMBRE_FIELD = Target.the("Campo de nombre").locatedBy("#first-name");
    public static final Target APELLIDO_FIELD = Target.the("Campo de apellido").locatedBy("#last-name");
    public static final Target CODIGO_POSTAL_FIELD = Target.the("Campo de código Postal").locatedBy("#postal-code");
    public static final Target BOTON_CONTINUAR = Target.the("Botón continuar compra").locatedBy("#continue");
    public static final Target BOTON_FINISH = Target.the("Botón para finalizar").locatedBy("#finish");
    public static final Target MENSAJE_CONFIRMACION = Target.the("Mensaje de confirmación").locatedBy(".complete-header");

}