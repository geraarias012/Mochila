/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mochila;

/**
 *
 * @author Gerardo Arias
 */
public class Mochila {
    private int pesoMaximo;
    private Objetos[] listaObjetos;
    
    public Mochila(int pesoMaximo, int numObjetos){
        this.pesoMaximo = pesoMaximo;
        this.listaObjetos = new Objetos[numObjetos];
    }
    
}
