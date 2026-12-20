package Task;

public class Task_4 {

    public static void main(String[] args) {
        int size = 10;
        char[][] triangle = new char[size][size];

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (j <= i) {
                    triangle[i][j] = '+';
                } else {
                    triangle[i][j] = ' ';
                }
            }
        }

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(triangle[i][j]);
            }
            System.out.println();
        }
    }
}
