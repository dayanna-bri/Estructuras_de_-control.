package EstructurasDeControl;

import java.util.Scanner;
/**
 *
 * @author [Brithany Dayanna Chamorro Perez]
 */
public class UnDecimoEjercicio {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        int num, mayor=0, menor=0;
        for (int i=1; i<=10; i++){
            System.out.println("Ingrese el numero " + i + ":");
            num=sc.nextInt();
            if (i==1){
            mayor=num;
            menor=num;
            }else{
                if (num>mayor){
                mayor= num;     
                }
                if (num<menor){
                    menor= num;
                }
            }
        }
        System.out.println("El numero mayor es: " + mayor);
        System.out.println("El numero menor es: " + menor);
    }   
}