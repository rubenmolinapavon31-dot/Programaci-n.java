public class R7_Ej11 {
    public static void main(String[] args) {
        int[][] num = new int[3][6]; // las posiciones sin asignar valen 0

        num[0][0] = 0;
        num[0][1] = 30;
        num[0][2] = 2;
        num[0][5] = 5;
        num[1][0] = 75;
        num[1][4] = 0;
        num[2][2] = -2;
        num[2][3] = 9;
        num[2][5] = 11;

        System.out.println("Array num\tCol 0\tCol 1\tCol 2\tCol 3\tCol 4\tCol 5");
        for (int i = 0; i < 3; i++) {
            System.out.print("Fila " + i + "\t\t");
            for (int j = 0; j < 6; j++) {
                System.out.print(num[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
