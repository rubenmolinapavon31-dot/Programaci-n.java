import java.util.Scanner;

public class R6_Ej8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una cadena: ");
        String cadena = sc.nextLine();

        String resultado = "";
        for (int i = 0; i < cadena.length(); i++) {
            char c = cadena.charAt(i);
            if (Character.isUpperCase(c)) {
                resultado += Character.toLowerCase(c);
            } else if (Character.isLowerCase(c)) {
                resultado += Character.toUpperCase(c);
            } else {
                resultado += c;
            }
        }
        System.out.println("Resultado: " + resultado);
    }
}
