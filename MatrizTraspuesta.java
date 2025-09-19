import java.util.Arrays;
import java.util.Scanner;

public class MatrizTraspuesta {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("ingrese los numeros para la matriz");
        int[][] matriz = new int[3][2];
        int[][] matrizTraspuesta = new int[2][3];

        for (int i = 0; i < matriz.length; i++) {
            for (int b = 0; b < matriz[i].length; b++) {
                matriz[i][b] = scanner.nextInt();
            }
        }

        for(int d = 0; d < matriz.length; d ++){
            for(int s = 0; s < matriz[d].length; s++){
                matrizTraspuesta[s][d] = matriz [d][s];
            }
        }
        System.out.println(Arrays.deepToString(matriz));
        System.out.println(Arrays.deepToString(matrizTraspuesta));
        scanner.close();
    }
}
