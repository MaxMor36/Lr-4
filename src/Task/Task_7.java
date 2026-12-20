package Task;

public class Task_7 {

    public static void main(String[] args) {
        int rows = 10;
        int columns = 10;
        int[][] mass = new int[rows][columns];
        int value = 1;

        for (int i = 0; i < rows; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < columns; j++) {
                    mass[i][j] = value;
                    value++;
                }
            } else {
                for (int j = columns - 1; j >= 0; j--) {
                    mass[i][j] = value;
                    value++;
                }
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.printf("%4d", mass[i][j]);
            }
            System.out.println();
        }
    }
}
