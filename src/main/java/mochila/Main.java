/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mochila;

/**
 *
 * @author Gerardo Arias
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Objetos obj1 = new Objetos();
        obj1.setPeso(1);
        obj1.setBeneficio(4);
        System.out.println("peso: "+obj1.getPeso()+" beneficio:"+obj1.getBeneficio());
    }
    
}
