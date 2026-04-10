package com.saucedemo.tasks;

import com.saucedemo.interfaces.CarritoInterface;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class TareaCompletarCompra implements Task {

    public TareaCompletarCompra( ) {
    }
    public static TareaCompletarCompra Checkout() {
        return instrumented(TareaCompletarCompra.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor){
        actor.attemptsTo(
                Click.on(CarritoInterface.BOTON_CARRITO),
                Click.on(CarritoInterface.BOTON_CHECKOUT)
        );
    }


}