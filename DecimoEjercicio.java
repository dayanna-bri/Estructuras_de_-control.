package EstructurasDeControl;
import java.util.Scanner;
/**
 * @author [Brithany Dayanna Chamorro Pérez]
 */
public class DecimoEjercicio {
     public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        int num, suma=0;
        double prom;
        for (int i=1; i<=10; i++){
            System.out.println("Ingrese el numero " + i + ":");
            num=sc.nextInt();
            suma = suma + num;
        }
        prom= (double) suma / 10;
        System.out.println("La suma total es: " + suma);
        System.out.println("El promedio es: " + prom);
    }
}

