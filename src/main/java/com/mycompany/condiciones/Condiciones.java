
package com.mycompany.condiciones;


import java.util.Scanner;

public class Condiciones {

    public static void main(String[] args) {
     
       double nota;
       
        System.out.println("ingresa su nota de curso");
        
        Scanner capturanota = new Scanner(System.in);
        
        nota = capturanota.nextDouble();
        
        
        if (nota > 3) {
        
        
        System.out.println("felicidades aprobaste con: " + nota);
        
        if (nota == 3)
        
            System.out.println("has pasado raspado con: " + nota);
        }else{
            
            if (nota < 3) {
                
             System.out.println("perdiste la materia con: " + nota);   
            }    
                
            }
            
            int opcion;
            System.out.println("elegir estado civil");
            
            System.out.println("estado civil 1: casado 2: separado 3: viudo 4: divorciado 5: otro");
            
            Scanner capturaestado = new Scanner(System.in);
            opcion = capturaestado.nextInt();
            
            String estadocivil = "";
            
            switch(opcion)
            {
                
                case 0:
                    estadocivil = "valor no especificado";
                    break;
                case 1:
                    estadocivil = "casado";
                    break;    
                case 2:
                    estadocivil = "separado";
                    break;
                case 3:
                    estadocivil = "viudo";
                    break;
                case 4:
                    estadocivil = "divorciado";
                    break;
                case 5:
                    estadocivil = "otro";
                    break;
            
                default:
                    
                      estadocivil = "elige una de estas opciones 1, 2, 3, 4, 5";
            } 
                      System.out.println("el estado de filipino es: " + estadocivil);
            
    int suma = 0;
    int i=0;
    while (suma<=100)
    {
       i++;
       suma=suma+i;  
    }
    System.out.println("la suma de i=1. " + i + " es " + suma);
        
        
        
        
     }
}
