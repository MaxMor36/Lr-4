package Task;

import java.util.Random;

public class Task_6 {

    public static void main(String[] args) {
        Random random = new Random();

        int rows = 10;
        int columns = 10;
        int[][] source = new int[rows][columns];

        // Заполняем массив случайными числами от 10 до 99
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                source[i][j] = random.nextInt(90) + 10;
            }
        }

        int deleteRow = random.nextInt(rows);
        int deleteColumn = random.nextInt(columns);

        int[][] result = new int[rows - 1][columns - 1];

        int newRow = 0;
        for (int i = 0; i < rows; i++) {
            if (i == deleteRow) {
                continue;
            }
            int newColumn = 0;
            for (int j = 0; j < columns; j++) {
                if (j == deleteColumn) {
                    continue;
                }
                result[newRow][newColumn] = source[i][j];
                newColumn++;
            }
            newRow++;
        }

        System.out.println("Исходный массив:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.printf("%4d", source[i][j]);
            }
            System.out.println();
        }

        System.out.println("Удалена строка с индексом " + deleteRow
                + " и столбец с индексом " + deleteColumn);
        System.out.println("Массив после удаления:");
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                System.out.printf("%4d", result[i][j]);
            }
            System.out.println();
        }
    }
}
