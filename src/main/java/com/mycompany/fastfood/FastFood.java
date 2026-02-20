/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fastfood;

import com.mycompany.fastfood.director.Director;
import com.mycompany.fastfood.hamburguesa.Hamburguesa;
import com.mycompany.fastfood.hamburguesa.builder.*;

/**
 *
 * @author DANIE
 */
public class FastFood {

    public static void main(String[] args) {
        Director director = new Director();

        HamburguesaBuilder clasicaBuilder = new HamburguesaClasicaBuilder();
        director.construirHamburguesaCompleta(clasicaBuilder);
        Hamburguesa h1 = clasicaBuilder.getResultado();
        h1.mostrar();

        HamburguesaBuilder especialBuilder = new HamburguesaEspecialBuilder();
        director.construirHamburguesaBasica(especialBuilder);
        Hamburguesa h2 = especialBuilder.getResultado();
        h2.mostrar();
    }
}