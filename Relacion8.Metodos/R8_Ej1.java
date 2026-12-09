import java.util.Scanner;

public class R8_Ej1 {
     public static String convierteEnPalotes(int n) {
        String numero = String.valueOf(n);
        String resultado = "";

        for (int i = 0; i < numero.length(); i++) {
            int digito = numero.charAt(i) - '0';

            // Un palote por cada unidad del dígito
            for (int j = 0; j < digito; j++) {
                resultado = resultado + "|";
            }

            if (i < numero.length() - 1) {
                resultado = resultado + "-";
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        int n = 470213;
        System.out.println(n + " en palotes: " + convierteEnPalotes(n));
    }
}
