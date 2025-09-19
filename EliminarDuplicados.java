import java.util.*;

public class EliminarDuplicados {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("¿Cuántos números desea ingresar?: ");
        int cantidad = scanner.nextInt();

        int[] numeros = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese el número " + (i+1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        Set<Integer> sinDuplicados = new LinkedHashSet<>();
        for (int numero : numeros) {
            sinDuplicados.add(numero);
        }

        int[] resultado = new int[sinDuplicados.size()];
        int i = 0;
        for (int numero : sinDuplicados) {
            resultado[i++] = numero;
        }

        System.out.println("\n Array original: " + Arrays.toString(numeros));
        System.out.println("Array sin duplicados: " + Arrays.toString(resultado));

        scanner.close();
    }
}

