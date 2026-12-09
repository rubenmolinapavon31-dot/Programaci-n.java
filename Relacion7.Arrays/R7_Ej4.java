import java.util.Scanner;

public class R7_Ej4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tamaño del primer array: ");
        int n1 = sc.nextInt();
        int[] a = new int[n1];
        for (int i = 0; i < n1; i++) {
            System.out.print("a[" + i + "]: ");
            a[i] = sc.nextInt();
        }
        System.out.print("Tamaño del segundo array: ");
        int n2 = sc.nextInt();
        int[] b = new int[n2];
        for (int i = 0; i < n2; i++) {
            System.out.print("b[" + i + "]: ");
            b[i] = sc.nextInt();
        }

        // El resultado tiene el tamaño del array más grande
        int tam = Math.max(n1, n2);
        int[] resultado = new int[tam];
        for (int i = 0; i < tam; i++) {
            if (i < n1 && i < n2) {
                resultado[i] = Math.max(a[i], b[i]);
            } else if (i < n1) {
                resultado[i] = a[i];
            } else {
                resultado[i] = b[i];
            }
        }

        System.out.print("Resultado: ");
        for (int i = 0; i < tam; i++) {
            System.out.print(resultado[i] + " ");
        }
        System.out.println();
    }
}
