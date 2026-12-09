import java.util.Scanner;

public class R8_Ej3 {
    public static void linea(char caracter, int repeticiones) {
        for (int i = 0; i < repeticiones; i++) {
            System.out.print(caracter);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduzca la altura de la figura: ");
        int altura = sc.nextInt();

        for (int i = altura; i >= 1; i--) {
            linea('*', i);
        }

        sc.close();
    }
}

