package Timus;

import java.util.Scanner;

public class Timus_2100 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        int guests = n + 2;

        for (int i = 0; i < n; i++) {
            String answer = in.next();

            if (answer.endsWith("+one")) {
                guests++;
            }
        }

        if (guests == 13) {
            guests++;
        }

        int cost = guests * 100;
        System.out.println(cost);

        in.close();
    }
}
