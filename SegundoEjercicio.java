
package EstructurasDeControl;

    import java.util.Scanner;
public class SegundoEjercicio {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        int num1, num2, suma, resta, mult;
        double div, resid;
        System.out.println("Ingrese el primer numero");
        num1=sc.nextInt();
        System.out.println("Ingrese el segundo numero");
        num2=sc.nextInt();
        suma= num1 + num2;
        resta= num1 - num2;
        mult= num1 * num2;
        div= (double)num1 / num2;
        resid= num1 % num2;
        
        
        System.out.println("La suma es:" + suma);
        System.out.println("La resta es:" + resta);
        System.out.println("La multiplicacion es:" + mult);
        System.out.println("La division es:" + div);
        System.out.println("El residuo es:" + resid);
        
    }
}

