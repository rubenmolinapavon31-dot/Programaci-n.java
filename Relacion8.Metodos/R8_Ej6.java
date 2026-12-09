import java.util.Random;
import java.util.Scanner;

public class R8_Ej6 {
    public static int[] generaArrayInt(int n, int minimo, int maximo) {
        Random random = new Random();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = random.nextInt(maximo - minimo + 1) + minimo;
        }
        return array;
    }

    // Devuelve el mínimo del array
    public static int minimoArrayInt(int[] array) {
        int minimo = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < minimo) {
                minimo = array[i];
            }
        }
        return minimo;
    }

    // Devuelve el máximo del array
    public static int maximoArrayInt(int[] array) {
        int maximo = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > maximo) {
                maximo = array[i];
            }
        }
        return maximo;
    }

    // Devuelve la media del array
    public static double mediaArrayInt(int[] array) {
        int suma = 0;
        for (int i = 0; i < array.length; i++) {
            suma += array[i];
        }
        return (double) suma / array.length;
    }

    // Dice si un número está dentro del array
    public static boolean estaEnArrayInt(int[] array, int numero) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == numero) {
                return true;
            }
        }
        return false;
    }

    // Devuelve la posición (índice) de un número en el array, o -1 si no está
    public static int posicionEnArray(int[] array, int numero) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == numero) {
                return i;
            }
        }
        return -1;
    }

    // Le da la vuelta a un array (devuelve un array nuevo)
    public static int[] volteaArrayInt(int[] array) {
        int[] resultado = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            resultado[i] = array[array.length - 1 - i];
        }
        return resultado;
    }

    // Rota n posiciones a la derecha (devuelve un array nuevo)
    public static int[] rotaDerechaArrayInt(int[] array, int n) {
        int[] resultado = new int[array.length];
        n = n % array.length;
        for (int i = 0; i < array.length; i++) {
            resultado[(i + n) % array.length] = array[i];
        }
        return resultado;
    }

    // Rota n posiciones a la izquierda (devuelve un array nuevo)
    public static int[] rotaIzquierdaArrayInt(int[] array, int n) {
        int[] resultado = new int[array.length];
        n = n % array.length;
        for (int i = 0; i < array.length; i++) {
            resultado[i] = array[(i + n) % array.length];
        }
        return resultado;
    }

    // Método auxiliar para mostrar un array por pantalla
    public static void muestraArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    // Programa de prueba de la biblioteca
    public static void main(String[] args) {
        int[] numeros = generaArrayInt(8, 1, 50);

        System.out.print("Array generado: ");
        muestraArray(numeros);

        System.out.println("Mínimo: " + minimoArrayInt(numeros));
        System.out.println("Máximo: " + maximoArrayInt(numeros));
        System.out.println("Media: " + mediaArrayInt(numeros));

        int buscado = numeros[3];
        System.out.println("¿Está el " + buscado + "? " + estaEnArrayInt(numeros, buscado));
        System.out.println("Posición del " + buscado + ": " + posicionEnArray(numeros, buscado));
        System.out.println("¿Está el 999? " + estaEnArrayInt(numeros, 999));
        System.out.println("Posición del 999: " + posicionEnArray(numeros, 999));

        System.out.print("Volteado: ");
        muestraArray(volteaArrayInt(numeros));

        System.out.print("Rotado 2 a la derecha: ");
        muestraArray(rotaDerechaArrayInt(numeros, 2));

        System.out.print("Rotado 2 a la izquierda: ");
        muestraArray(rotaIzquierdaArrayInt(numeros, 2));
    }
}