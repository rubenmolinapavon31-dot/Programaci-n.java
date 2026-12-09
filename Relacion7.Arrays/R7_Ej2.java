import java.util.Scanner;

public class R7_Ej2 {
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

        String masLargo = palabras[0];
        for (int i = 1; i < n; i++) {
            if (palabras[i].length() > masLargo.length()) {
                masLargo = palabras[i];
            }
        }
        System.out.println("El String más largo es: " + masLargo);
    }
}
