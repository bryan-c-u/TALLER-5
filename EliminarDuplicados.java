
import java.util.Scanner;


public class EliminarDuplicados {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int [] numeros = new int[10];

        System.out.println("Ingrese diez numeros ");
        for(int i = 0 ; i < numeros.length ; i++){
            numeros[i] = scanner.nextInt();
        }


        for(int i = 0; i< numeros.length; i++ ){
            if(numeros[i] == numeros[i]){
                
            }
        }
        scanner.close();
    }
}
