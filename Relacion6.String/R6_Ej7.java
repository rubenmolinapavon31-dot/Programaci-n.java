import java.util.Scanner;

public class R6_Ej7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una cadena: ");
        String cadena = sc.nextLine();

        String t1;
        do {
            System.out.print("Introduce el primer carácter: ");
            t1 = sc.nextLine();
        } while (t1.length() != 1);

        String t2;
        do {
            System.out.print("Introduce el segundo carácter: ");
            t2 = sc.nextLine();
        } while (t2.length() != 1);

        char c1 = t1.charAt(0);
        char c2 = t2.charAt(0);

        String resultado = "";
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == c1) {
                resultado += c2;
            } else {
                resultado += cadena.charAt(i);
            }
        }
        System.out.println("Resultado: " + resultado);
    }
}
