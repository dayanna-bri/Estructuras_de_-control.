package EstructurasDeControl;
import java.util.Scanner;
/**
 * @author [Brithany Dayanna Chamorro Pérez]
 */
public class QuintoEjercicio {
     public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        double calif;
        System.out.println("Ingrese la calificacion de un estudiante");
        calif=sc.nextDouble();
        if (calif >=9 && calif <=10){
         System.out.println("Excelente");
        }else 
            if (calif>=8 && calif<9){
            System.out.println("Muy bueno");
            }else 
                if (calif>=7 && calif<8){
                    System.out.println("Bueno");
                }else 
                    if (calif>=5 && calif<7){
                        System.out.println("Regular");
                    }else
                        if (calif>=0 && calif<5) {
                            System.out.println("Deficiente");
                        }     
    }
}
