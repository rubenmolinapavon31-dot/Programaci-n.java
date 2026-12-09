import java.util.Scanner;

public class R7_Ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tamaño del array: ");
        int n = sc.nextInt();
        sc.nextLine();
        String[] palabras = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("String " + i + ": ");
            palabras[i] = sc.nextLine();
        }
        System.out.print("Introduce un carácter: ");
        char letra = sc.nextLine().charAt(0);

        System.out.println("Strings que empiezan por '" + letra + "':");
        for (int i = 0; i < n; i++) {
            if (palabras[i].length() > 0 && palabras[i].charAt(0) == letra) {
                System.out.println(palabras[i]);
            }
        }
    }
}
