import java.util.Scanner;

public class R6_Ej3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una cadena: ");
        String cadena = sc.nextLine();

        String texto;
        do {
            System.out.print("Introduce un carácter: ");
            texto = sc.nextLine();
            if (texto.length() != 1) {
                System.out.println("Debe ser un único carácter");
            }
        } while (texto.length() != 1);
        char caracter = texto.charAt(0);

        int veces = 0;
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == caracter) {
                veces++;
            }
        }
        System.out.println("El carácter '" + caracter + "' aparece " + veces + " veces");
    }
}
