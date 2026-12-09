public class R8_Ej4 {
 public static String convierteArrayEnString(int[] a) {
        String resultado = "";
        for (int i = 0; i < a.length; i++) {
            resultado = resultado + a[i];
        }
        return resultado;
    }

    public static void main(String[] args) {
        int[] a1 = {};
        int[] a2 = {8};
        int[] a3 = {6, 2, 5, 0, 1};

        System.out.println("a = { } -> \"" + convierteArrayEnString(a1) + "\"");
        System.out.println("a = { 8 } -> \"" + convierteArrayEnString(a2) + "\"");
        System.out.println("a = { 6, 2, 5, 0, 1 } -> \"" + convierteArrayEnString(a3) + "\"");
    }
}
