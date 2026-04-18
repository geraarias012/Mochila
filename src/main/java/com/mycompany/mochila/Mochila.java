/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.mochila;

/**
 *
 * @author isayq
 */
public class Mochila {

    
    public static void main(String[] args) {
       Elemento[] elementos = {
            new Elemento(1, 1),
            new Elemento(2, 2),
            new Elemento(4, 10),
            new Elemento(1, 2),
        };
 
        Mochila1 m_base = new Mochila1(15, elementos.length);
        Mochila1 m_opt = new Mochila1(15, elementos.length);
 
        llenarMochila(m_base, elementos, false, m_opt);
 
        System.out.println(m_opt);
    }
    

    

    private static void llenarMochila(Mochila1 m_base, Elemento[] elementos, boolean llena, Mochila1 m_opt) {
       
      //si esta llena
      if (llena) {
          //compruebo si tiene mas beneficio que otra
          if(m_base.getBeneficio() > m_opt.getBeneficio()) {
 
              Elemento[] elementosMochBase = m_base.getElementos();
              m_opt.clear();
 
              //metemos los elementos
              for (Elemento e : elementosMochBase) {
                  if (e != null) {
                      m_opt.aniadirElemento(e);
                  }
 
              }
 
          }
 
      } else {
          //Recorre los elementos
          for (int i = 0; i < elementos.length; i++) {
              //si existe el elemento
              if (!m_base.existeElemento(elementos[i])) {
                  //Si el peso de la mochila se supera, indicamos que esta llena
                  if (m_base.getPesoMaximo() > m_base.getPeso() + elementos[i].getPeso()) {
                      m_base.aniadirElemento(elementos[i]); //añadimos
                      llenarMochila(m_base, elementos, false, m_opt);
                      m_base.eliminarElemento(elementos[i]); // lo eliminamos
                  } else {
                      llenarMochila(m_base, elementos, true, m_opt);
                  }
 
              }
 
          }
 
      }
  
    }
}

    
