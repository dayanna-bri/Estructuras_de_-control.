
package EstructurasDeControl;

import java.util.Scanner;

public class PrimerEjercicio {

    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        String nombre;
        String carrera;
        int edad;
        double estatura;
        System.out.println("Ingrese un nombre");
        nombre=sc.nextLine();
        System.out.println("Ingrese su edad");
        edad=sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese su carrera");
        carrera=sc.nextLine();
        System.out.println("Ingrese su estatura");
        estatura=sc.nextDouble();
        
        System.out.println("Tu nombre es " + nombre + ", Tu edad es " + edad + ", estudias " + carrera + " y tu estatura es " + estatura);
    }
}
