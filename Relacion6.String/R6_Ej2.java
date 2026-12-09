import java.util.Scanner;

public class R6_Ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una cadena: ");
        String cadena = sc.nextLine();
        System.out.print("Introduce una subcadena: ");
        String sub = sc.nextLine();

        if (cadena.startsWith(sub)) {
            System.out.println("La cadena comienza por la subcadena");
        } else {
            System.out.println("La cadena NO comienza por la subcadena");
        }
    }
}
