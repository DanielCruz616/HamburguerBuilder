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
public interface HamburguesaBuilder {

    void reset();

    void buildPan();

    void buildCarne();

    void buildQueso();

    void buildExtras();

    Hamburguesa getResultado();
}

