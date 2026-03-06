/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t.s12;
import java.util.Scanner;
/**
 *
 * @author GF65
 */
public class TS12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    int [][] Asientos = new int[3][4];
    System.out.println("ingrese fila");
    int fila = sc.nextInt();
     System.out.println("ingrese columna");
    int columna = sc.nextInt();
     System.out.println("sillas ocupadas");
     Asientos[fila][columna]= 1;
     for(int i = 1 ; i < 3; i++){
         for(int j = 1 ; j < 4; j++){
         System.out.print(Asientos [i][j]);    
         
         }
         System.out.println();
         
     }
     
    
    }
    
}