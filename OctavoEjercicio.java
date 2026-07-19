
package EstructurasDeControl;
import java.util.Scanner;
/**
 * @author [Brithany Dayanna Chamorro Pérez]
 */
public class OctavoEjercicio {
     public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        String clave;
        do {
            System.out.println("Ingrese la clave");
            clave=sc.nextLine();
        } while (!clave.equals("java2026"));
         System.out.println("Acceso concedido"); 
        
    }
}
