import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*
        Random aleatorio = new Random();
        int D1,D2,sumaD1=0,sumaD2=0;
        System.out.println("BIENVENIDO");
        do {
            D1 = aleatorio.nextInt(6)+1;
            D2 =aleatorio.nextInt(6)+1;
            sumaD1+=D1;
            sumaD2+=D2;
            System.out.println("Dado 1 :" + D1);
            System.out.println("Dado 2 :" + D2);
        }while(D1!=D2);
        System.out.println("La suma de los valores del dado uno es : "+sumaD1);
        System.out.println("La suma de los valores del dado dos es : "+sumaD2);
        if(sumaD1>sumaD2){
            System.out.println("El ganador es el dado numero uno");
        }else if(sumaD1 < sumaD2){
            System.out.println("El ganador es el dado numero dos");
        }else{
            System.out.println("Execelnte hubo un empate");
        }
        System.out.println("A finalizado el programa");

         */


        Scanner teclado = new Scanner(System.in);
        int numeros, adivinador, intentos = 0;
        System.out.println("El usuario solo tiene 3 intentos para adivinar");
        numeros = (int) (Math.random() * 50) + 1;
        System.out.println(numeros);
        do {
            adivinador = teclado.nextInt();
            if (adivinador == numeros) {
                System.out.println("OHH adivinaste ");
                break;
            } else if (adivinador < numeros) {
                System.out.println("El digito es mayor");
            } else if (adivinador > numeros) {
                System.out.println("El digito es menor");
            }
            intentos++;
        } while (intentos < 3);
        if(intentos==3) {
            System.out.println("OHH ya utlizaste tus tres intentos y no adivibinaste");
        }
    }
}