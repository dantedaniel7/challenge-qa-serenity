package com.saucedemo.stepdefinitions;

import com.saucedemo.actores.ActorUsuario;
import com.saucedemo.tasks.TareaCompletarCompra;
import io.cucumber.java.en.And;

public class PasosCompletarCheckout {

    @And("procede a visualizar el carrito")
    public void procedeAlCheckout() throws InterruptedException {
        ActorUsuario.obtener().attemptsTo(
                TareaCompletarCompra.Checkout()

        );
        Thread.sleep(10000);
    }
}