import java.util.Scanner;

public class NumeroMagico {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese un numero entero positivo");

        int numero = scanner.nextInt();

       
        int digito = 0;

        while (numero >= 10) {
             int suma = 0;
            while (numero > 0) {

                digito = numero % 10;
                suma = suma + digito;
                numero = numero / 10;
            }
            numero = suma;
        }

        if (numero == 1) {
            System.out.println("El numero es magico");
        } else {
            System.out.println("el numero no es magico");
        }
        scanner.close();
    }
}