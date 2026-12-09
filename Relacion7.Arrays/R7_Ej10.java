import java.util.Scanner;

public class R7_Ej10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array = new int[20];
        for (int i = 0; i < 20; i++) {
            array[i] = (int) (Math.random() * 401); // 0 a 400
            System.out.print(array[i] + " ");
        }
        System.out.println();

        System.out.print("¿Qué números quiere resaltar? (1 - los múltiplos de 5, 2 - los múltiplos de 7): ");
        int opcion = sc.nextInt();

        int divisor = 5;
        if (opcion == 2) {
            divisor = 7;
        }

        for (int i = 0; i < 20; i++) {
            if (array[i] % divisor == 0) {
                System.out.print("[" + array[i] + "] ");
            } else {
                System.out.print(array[i] + " ");
            }
        }
        System.out.println();
    }
}
