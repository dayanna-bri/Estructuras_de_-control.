package EstructurasDeControl;
import java.util.Scanner;
/**
 * @author [Brithany Dayanna Chamorro Pérez]
 */
public class CuartoEjercicio {
     public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        double nota;
        System.out.println("Ingrese la nota de un estudiante");
        nota=sc.nextDouble();
        if (nota >=7){
         System.out.println("Aprobado");
        }else {
            System.out.println("Reprobado");
            }    
    }
}
