/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.taller3_1;

import java.util.Scanner;

/**
 *
 * @author juan
 */
public class Taller3_1 {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        
        double saldo = 1000000;     
        
        int option;
        
        do {     
            
System.out.println("***** CAJERO AUTOMÁTICO *****");
System.out.println("1. Consultar saldo");
System.out.println("2. Consignar dinero");
System.out.println("3. Retirar dinero");
System.out.println("4. Salir");
System.out.print("Seleccione una opción: ");
            

    option = sc.nextInt();
    

            switch (option) {

                case 1:
                    System.out.println("Su saldo actual es: " + saldo);
                    break;
                    
                    
               case 2:
                    System.out.println("ingrese en valor a consignar");
                    
                     double consignar =  sc.nextDouble();
                     
                     if (consignar >0) {saldo += consignar;
                         System.out.println("consignación exitosa, su consignación es: " + saldo);
                     } else { System.out.println("no se permiten valores negativos");
                            }
                     break;


                case 3:
                    System.out.println("ingrese en valor a retirar");
                    
                     double retiro =  sc.nextDouble();
                     
                     if (retiro <= saldo && retiro > 0) {
                        saldo -= retiro;
                        System.out.println("Retiro exitoso.");
                    } else {
                        System.out.println("Fondos insuficientes");
                    }
                    break;
                    
                    case 4:
                    System.out.println("Gracias por usar el cajero.");
                    break;

                     
           

                default:
                    System.out.println("Opción inválida");
                    break;
            }

        } while (option != 4);

    }
}