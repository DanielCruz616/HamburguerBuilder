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
public class HamburguesaEspecialBuilder implements HamburguesaBuilder{
    
    private Hamburguesa hamburguesa;

    public HamburguesaEspecialBuilder() {
        reset();
    }

    public void reset() {
        hamburguesa = new Hamburguesa();
    }

    public void buildPan() {
        hamburguesa.setTipoPan("Integral");
    }

    public void buildCarne() {
        hamburguesa.setTipoCarne("Pollo");
    }

    public void buildQueso() {
        hamburguesa.setQueso(false);
    }

    public void buildExtras() {
        hamburguesa.setIngredientesExtra("Pepinillos");
    }

    public Hamburguesa getResultado() {
        return hamburguesa;
    }
}

