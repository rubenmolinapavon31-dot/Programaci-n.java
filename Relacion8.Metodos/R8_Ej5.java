public class R8_Ej5 {
   public static int[] concatena(int[] a, int[] b) {
        int[] resultado = new int[a.length + b.length];

        for (int i = 0; i < a.length; i++) {
            resultado[i] = a[i];
        }
        for (int i = 0; i < b.length; i++) {
            resultado[a.length + i] = b[i];
        }
        return resultado;
    }

    public static String mostrar(int[] a) {
        String s = "{ ";
        for (int i = 0; i < a.length; i++) {
            s = s + a[i];
            if (i < a.length - 1) {
                s = s + ", ";
            }
        }
        return s + " }";
    }

    public static void main(String[] args) {
        int[] a = {8, 9, 0};
        int[] b = {1, 2, 3};

        int[] c = concatena(a, b);
        System.out.println("a = " + mostrar(a));
        System.out.println("b = " + mostrar(b));
        System.out.println("concatena(a, b) = " + mostrar(c));
    }
}