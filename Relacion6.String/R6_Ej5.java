import java.util.Scanner;

public class R6_Ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce nombre y apellidos: ");
        String nombre = sc.nextLine().trim();

        String[] partes = nombre.split("\\s+");
        String iniciales = "";
        for (int i = 0; i < partes.length; i++) {
            iniciales += Character.toUpperCase(partes[i].charAt(0));
        }
        System.out.println("Iniciales: " + iniciales);
    }
}
