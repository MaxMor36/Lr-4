package Timus;

import java.util.Scanner;

public class Timus_1820 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int k = in.nextInt();

        int minutes;
        if (n <= k) {
            minutes = 2;
        } else {
            minutes = (2 * n + k - 1) / k;
        }

        System.out.println(minutes);
        
        in.close();
    }
}
