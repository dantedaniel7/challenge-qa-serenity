package com.saucedemo.tasks;

import com.saucedemo.interfaces.CarritoInterface;
import com.saucedemo.interfaces.LoginInterface;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TareaFinalizarComprar implements Task {

    private final String nombre;
    private final String apellido;
    private final String codigoPostal;

    public TareaFinalizarComprar(String nombre, String apellido, String codigoPostal) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.codigoPostal = codigoPostal;
    }
    public static TareaFinalizarComprar finalizarCompra(String nombre, String apellido, String codigoPostal) {
        return instrumented(TareaFinalizarComprar.class, nombre, apellido, codigoPostal);
    }

    @Override
    public <T extends Actor> void performAs(T actor){
        actor.attemptsTo(
                Enter.theValue(nombre).into(CarritoInterface.NOMBRE_FIELD),
                Enter.theValue(apellido).into(CarritoInterface.APELLIDO_FIELD),
                Enter.theValue(codigoPostal).into(CarritoInterface.CODIGO_POSTAL_FIELD),
                WaitUntil.the(CarritoInterface.BOTON_CONTINUAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(CarritoInterface.BOTON_CONTINUAR),
                Click.on(CarritoInterface.BOTON_FINISH)

        );
    }



}