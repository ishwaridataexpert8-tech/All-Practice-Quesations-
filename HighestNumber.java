package Armstrong_Number;

import java.util.Scanner;

public class HighestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter four separate numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        int highest;

        // Structured nested comparisons
        if (a >= b) {
            if (a >= c) {
                if (a >= d) {
                    highest = a;
                } else {
                    highest = d;
                }
            } else {
                if (c >= d) {
                    highest = c;
                } else {
                    highest = d;
                }
            }
        } else {
            if (b >= c) {
                if (b >= d) {
                    highest = b;
                } else {
                    highest = d;
                }
            } else {
                if (c >= d) {
                    highest = c;
                } else {
                    highest = d;
                }
            }
        }

        System.out.println("The highest number is: " + highest);
        sc.close();
    }
}
