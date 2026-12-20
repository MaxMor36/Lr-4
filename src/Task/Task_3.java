package Task;

public class Task_3 {

    public static void main(String[] args) {
        int rows = 5;
        int columns = 10;
        int[][] mass = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                mass[i][j] = 2;
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print(mass[i][j]);
            }
            System.out.println();
        }
    }
}
