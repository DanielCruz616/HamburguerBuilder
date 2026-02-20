/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fastfood.hamburguesa;

/**
 *
 * @author DANIE
 */
public class Hamburguesa {
    
    private String tipoPan;
    private String tipoCarne;
    private boolean queso;
    private String ingredientesExtra;

    public void setTipoPan(String tipoPan) {
        this.tipoPan = tipoPan;
    }

    public void setTipoCarne(String tipoCarne) {
        this.tipoCarne = tipoCarne;
    }

    public void setQueso(boolean queso) {
        this.queso = queso;
    }

    public void setIngredientesExtra(String ingredientesExtra) {
        this.ingredientesExtra = ingredientesExtra;
    }

    public void mostrar() {
        System.out.println("=== HAMBURGUESA ===");
        System.out.println("Pan: " + tipoPan);
        System.out.println("Carne: " + tipoCarne);
        System.out.println("Queso: " + (queso ? "Si" : "No"));
        System.out.println("Extras: " + ingredientesExtra);
        System.out.println();
    }
}
