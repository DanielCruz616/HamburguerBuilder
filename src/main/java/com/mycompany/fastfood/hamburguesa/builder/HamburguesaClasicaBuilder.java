/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fastfood.hamburguesa.builder;

import com.mycompany.fastfood.hamburguesa.Hamburguesa;

/**
 *
 * @author DANIE
 */
public class HamburguesaClasicaBuilder implements HamburguesaBuilder {
    
    private Hamburguesa hamburguesa;

    public HamburguesaClasicaBuilder() {
        reset();
    }

    public void reset() {
        hamburguesa = new Hamburguesa();
    }

    public void buildPan() {
        hamburguesa.setTipoPan("Brioche");
    }

    public void buildCarne() {
        hamburguesa.setTipoCarne("Res");
    }

    public void buildQueso() {
        hamburguesa.setQueso(true);
    }

    public void buildExtras() {
        hamburguesa.setIngredientesExtra("Lechuga y tomate");
    }

    public Hamburguesa getResultado() {
        return hamburguesa;
    }
}

