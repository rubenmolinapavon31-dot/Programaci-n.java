public class R7_Ej12 {
    public static void main(String[] args) {
        int[][] tabla = new int[5][6]; // 4 filas + fila de sumas, 5 columnas + columna de sumas

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                tabla[i][j] = (int) (Math.random() * 101);
                tabla[i][5] += tabla[i][j]; // suma de la fila
                tabla[4][j] += tabla[i][j]; // suma de la columna
                tabla[4][5] += tabla[i][j]; // total
            }
        }

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print(tabla[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
