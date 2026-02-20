/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fastfood.director;

import com.mycompany.fastfood.hamburguesa.builder.HamburguesaBuilder;

/**
 *
 * @author DANIE
 */
public class Director {
    
    public void construirHamburguesaCompleta(HamburguesaBuilder builder) {
        builder.reset();
        builder.buildPan();
        builder.buildCarne();
        builder.buildQueso();
        builder.buildExtras();
    }

    public void construirHamburguesaBasica(HamburguesaBuilder builder) {
        builder.reset();
        builder.buildPan();
        builder.buildCarne();
    }
}

