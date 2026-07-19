
package EstructurasDeControl;
import java.util.Scanner;
/**
 * @author [Brithany Dayanna Chamorro Pérez]
 */
public class TercerEjercicio {
     public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        int edad;
        System.out.println("Ingrese la edad de una persona");
        edad=sc.nextInt();
        if (edad >=18){
         System.out.println("Es mayor de edad");
        }   
    }
}
