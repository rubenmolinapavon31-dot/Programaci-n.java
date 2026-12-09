import java.util.Scanner;

public class R7_Ej8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] lista = new int[100];
        for (int i = 0; i < 100; i++) {
            lista[i] = (int) (Math.random() * 21); // 0 a 20
            System.out.print(lista[i] + " ");
        }
        System.out.println();

        System.out.print("Valor a cambiar: ");
        int viejo = sc.nextInt();
        System.out.print("Nuevo valor: ");
        int nuevo = sc.nextInt();

        for (int i = 0; i < 100; i++) {
            if (lista[i] == viejo) {
                lista[i] = nuevo;
            }
            System.out.print(lista[i] + " ");
        }
        System.out.println();
    }
}
