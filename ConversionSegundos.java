import java.util.Scanner;

public class ConversionSegundos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese una cantidad de segundos");
        int segundos = scanner.nextInt();

        int horas = segundos / 3600;

        int sobrante = segundos % 3600;

        int minutos = sobrante / 60;

        int segundos2 = sobrante % 60;


        System.err.println(String.format("La hora es: %02d:%02d:%02d", horas, minutos, segundos2));
        scanner.close();
    }
}
