import java.util.Scanner;

public class R8_Ej2 {
     public static String convierteEnPalabras(int n) {
        String[] palabras = {"cero", "uno", "dos", "tres", "cuatro",
                             "cinco", "seis", "siete", "ocho", "nueve"};
        String numero = String.valueOf(n);
        String resultado = "";

        for (int i = 0; i < numero.length(); i++) {
            int digito = numero.charAt(i) - '0';
            resultado = resultado + palabras[digito];

            if (i < numero.length() - 1) {
                resultado = resultado + ", ";
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        int n = 470213;
        System.out.println(n + " en palabras: " + convierteEnPalabras(n));
    }
}
