package Task;

import java.util.Random;

public class Task_5 {

    public static void main(String[] args) {
        Random random = new Random();
        int rows = 3;
        int columns = 5;
        int[][] mass = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                mass[i][j] = random.nextInt(50) + 1;
            }
        }

        System.out.println("Исходный массив:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.printf("%4d", mass[i][j]);
            }
            System.out.println();
        }

        int[][] transposed = new int[columns][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                transposed[j][i] = mass[i][j];
            }
        }

        System.out.println("Зеркальный массив:");
        for (int i = 0; i < columns; i++) {
            for (int j = 0; j < rows; j++) {
                System.out.printf("%4d", transposed[i][j]);
            }
            System.out.println();
        }
    }
}
