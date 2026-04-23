/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp3_ej1;

/**
 *
 * @author ET20 - Alumno
 */
public class TP3_EJ1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

          int contador = 1;
        
        while(contador <= 100){
            System.out.println("Valor de contador = " + contador);
            contador++;
         }
        
        
        do {
            System.out.println(contador);
            contador++;
        } while (contador <= 100);
        
        
        for ( contador = 1; contador <= 100; contador++) {
             System.out.println(contador);
        }
    }   
    
}   



   
    

