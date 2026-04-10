package com.saucedemo.stepdefinitions;

import com.saucedemo.actores.ActorUsuario;
import com.saucedemo.tasks.TareaDeLogin;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;

public class PasosLogin {

    @Before
    public void setUp() throws Exception {
        ActorUsuario.inicializar();
    }
    @Given("el usuario se logea con {string} y {string}")
    public void elUsuarioSeLogeaCon(String usuario, String password) throws InterruptedException{
        ActorUsuario.obtener().attemptsTo(
                TareaDeLogin.iniciarSesionconCredenciales(usuario, password)
        );
        Thread.sleep(10000);

    }

    @After
    public void tearDown() throws Exception {
        ActorUsuario.limpiar();
    }
}