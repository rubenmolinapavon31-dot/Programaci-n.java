import java.util.Scanner;

public class R7_Ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        int sumaPos = 0, contPos = 0, sumaNeg = 0, contNeg = 0;
        for (int i = 0; i < 10; i++) {
            if (numeros[i] > 0) {
                sumaPos += numeros[i];
                contPos++;
            } else if (numeros[i] < 0) {
                sumaNeg += numeros[i];
                contNeg++;
            }
        }

        if (contPos > 0) {
            System.out.println("Media de los positivos: " + (double) sumaPos / contPos);
        } else {
            System.out.println("No hay números positivos");
        }
        if (contNeg > 0) {
            System.out.println("Media de los negativos: " + (double) sumaNeg / contNeg);
        } else {
            System.out.println("No hay números negativos");
        }
    }
}
