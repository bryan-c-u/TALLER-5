import java.util.ArrayList;
import java.util.Scanner;

public class PromedioNotas {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(java.util.Locale.US);
        ArrayList<Double> notas = new ArrayList<>();

        System.out.println("Cuantas notas desea ingresar");
        int numeronotas = scanner.nextInt();
        for (int i = 0; i < numeronotas; i++) {
            System.out.println("Ingrese las notas");
            double numero = scanner.nextDouble();
            if (numero > 0 && numero <= 5) {
                notas.add(numero);
            } else {
                System.out.println("Numero fuera del limite intente de nuevo");
                i--;
            }
        }
        double notaMasAlta = notas.get(0);
        double notaMasBaja = notas.get(0);

        for (int i = 0; i < notas.size(); i++) {
            if (notas.get(i) > notaMasAlta) {
                notaMasAlta = notas.get(i);
            }
            if (notas.get(i) < notaMasBaja) {
                notaMasBaja = notas.get(i);
            }
        }

        double promedio = 0;
        for (int a = 0; a < notas.size(); a++) {
            promedio += notas.get(a);
        }
        promedio = promedio / notas.size();

        System.out.println("Su promedio es : " + promedio);
        System.out.println("La nota mas alta es : " + notaMasAlta);
        System.out.println("La nota mas baja es : " + notaMasBaja);

        scanner.close();
    }
}
