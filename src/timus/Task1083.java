package timus;

import java.util.Scanner;

public class Task1083 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        String symbols = in.next();

        int k = symbols.length();
        int result = 1;

        for (int i = n; i > 0; i = i - k) {
            result = result * i;
        }

        System.out.println(result);

        in.close();
    }
}