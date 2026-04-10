package com.saucedemo.stepdefinitions;

import com.saucedemo.actores.ActorUsuario;
import com.saucedemo.questions.PreguntaMensajeConfirmacion;
import com.saucedemo.tasks.TareaCompletarCompra;
import com.saucedemo.tasks.TareaFinalizarComprar;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;


import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class PasosCompletarCompra {

    @And("completa el formulario de compra con {string}, {string} y {string}")
    public void completaFormularioCon(String nombre, String apellido, String codigoPostal) throws InterruptedException {
        ActorUsuario.obtener().attemptsTo(
                TareaFinalizarComprar.finalizarCompra(nombre,apellido,codigoPostal)
        );
        Thread.sleep(10000);
    }
    @Then("el mensaje de compra exitosa debe ser {string}")
    public void elMensajeDeCompraExitosaDebeSer(String mensajeEsperado) throws InterruptedException {
        ActorUsuario.obtener().should(
                seeThat(
                        "Validación del mensaje de confirmación", actor-> PreguntaMensajeConfirmacion.esVisible().answeredBy(actor).toLowerCase(),containsString(mensajeEsperado.toLowerCase())
                )
        );

    }
}