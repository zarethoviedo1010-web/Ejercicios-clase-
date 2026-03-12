import java.util.Random;
public class Main {
    public static void main(String[] args) {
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
    }
}