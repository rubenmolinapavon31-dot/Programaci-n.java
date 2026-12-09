import java.util.Scanner;

public class R6_Ej9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una cadena: ");
        String cadena = sc.nextLine();
        System.out.print("Introduce una subcadena: ");
        String sub = sc.nextLine();

        if (cadena.contains(sub)) {
            System.out.println("La cadena contiene la subcadena");
        } else {
            System.out.println("La cadena NO contiene la subcadena");
        }
    }
}
