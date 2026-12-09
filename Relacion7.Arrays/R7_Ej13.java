public class R7_Ej13 {
    public static void main(String[] args) {
        String[] pais = {"España", "Rusia", "Japón", "Australia"};
        int[][] estaturas = new int[4][10];

        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\tMED\tMIN\tMAX");
        for (int i = 0; i < 4; i++) {
            int suma = 0;
            int min = 211;
            int max = 0;
            System.out.print(pais[i] + ":\t");
            for (int j = 0; j < 10; j++) {
                estaturas[i][j] = (int) (Math.random() * 71) + 140; // 140 a 210
                suma += estaturas[i][j];
                if (estaturas[i][j] < min) {
                    min = estaturas[i][j];
                }
                if (estaturas[i][j] > max) {
                    max = estaturas[i][j];
                }
                System.out.print(estaturas[i][j] + " ");
            }
            System.out.println("| " + (suma / 10) + "\t" + min + "\t" + max);
        }
    }
}
