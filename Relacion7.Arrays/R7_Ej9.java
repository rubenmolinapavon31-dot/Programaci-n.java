public class R7_Ej9 {
    public static void main(String[] args) {
        int[] array = new int[20];
        for (int i = 0; i < 20; i++) {
            array[i] = (int) (Math.random() * 101);
        }

        System.out.print("Original: ");
        for (int i = 0; i < 20; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        int[] aux = new int[20];
        int pos = 0;
        // Primero los pares
        for (int i = 0; i < 20; i++) {
            if (array[i] % 2 == 0) {
                aux[pos] = array[i];
                pos++;
            }
        }
        // Después los impares
        for (int i = 0; i < 20; i++) {
            if (array[i] % 2 != 0) {
                aux[pos] = array[i];
                pos++;
            }
        }
        array = aux;

        System.out.print("Pares primero: ");
        for (int i = 0; i < 20; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}
