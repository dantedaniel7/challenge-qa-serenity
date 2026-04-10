package com.saucedemo.stepdefinitions;

import com.saucedemo.actores.ActorUsuario;
import com.saucedemo.tasks.TareaDeAgregarAlCarrito;
import com.saucedemo.tasks.TareaDeLogin;
import io.cucumber.java.en.When;

import java.util.Arrays;


public class PasosAgregarAlCarrito {

    @When("el usuario agrega dos productos al carrito")
    public void elUsuarioAgregaDosProductosAlCarrito() throws InterruptedException {
        ActorUsuario.obtener().attemptsTo(
                TareaDeAgregarAlCarrito.agregarProductos(Arrays.asList("Sauce Labs Backpack", "Sauce Labs Bike Light"))

        );
        Thread.sleep(10000);
    }
}