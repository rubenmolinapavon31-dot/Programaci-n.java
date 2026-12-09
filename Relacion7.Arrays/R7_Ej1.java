import java.util.Scanner;

public class R7_Ej1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tamaño del array: ");
        int n = sc.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Elemento " + i + ": ");
            array[i] = sc.nextInt();
        }
        System.out.print("Valor a buscar: ");
        int valor = sc.nextInt();

        int veces = 0;
        for (int i = 0; i < n; i++) {
            if (array[i] == valor) {
                veces++;
            }
        }
        System.out.println("El valor " + valor + " aparece " + veces + " veces");
    }
}
