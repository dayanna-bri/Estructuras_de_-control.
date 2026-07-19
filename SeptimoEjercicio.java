package EstructurasDeControl;

import java.util.Scanner;
/**
 *
 * @author [Brithany Dayanna Chamorro Perez]
 */
public class SeptimoEjercicio {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        int num=0, posit=0, suma=0;

        while (num >= 0) {
        System.out.println("Ingrese un numero positivo");
        num = sc.nextInt();
          if (num >= 0) {
            suma = suma + num;
            posit = posit + 1;
          }
        }
        System.out.println("La cantidad de numeros es: " + posit);
        System.out.println("La suma total de los numeros es: " + suma);  
    } 
     
}