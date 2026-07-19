package EstructurasDeControl;
import java.util.Scanner;
/**
 * @author [Brithany Dayanna Chamorro Pérez]
 */
public class NovenoEjercicio {
     public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        int num;
         System.out.println("Ingrese un numero");
         num=sc.nextInt();
         for (int i=1; i<=12; i++){
             System.out.println(num + "x" + i + "=" + (num*i));
         }
    }
}
