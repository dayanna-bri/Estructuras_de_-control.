
package EstructurasDeControl;

import java.util.Scanner;
/**
 *
 * @author [Brithany Dayanna Chamorro Perez]
 */
public class SextoEjercicio {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        int num;
        String dia;
        System.out.println("Ingrese un numero entre 1 y 7");
        num = sc.nextInt();
        switch (num) {
            case 1:
                dia = "Lunes";
                break;
            case 2:
                dia = "Martes";
                break;
            case 3:
                dia = "Miercoles";
                break;
            case 4:
                dia = "Jueves";
                break;
            case 5:
                dia = "Viernes";
                break;
            case 6:
                dia = "Sabado";
                break;
            case 7:
                dia = "Domingo";
                break;
            default:
                dia = "Opcion no valida";
                break;
        }
        System.out.println("El dia de la semana es " + dia);
    }
}
