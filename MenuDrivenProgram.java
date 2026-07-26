package Armstrong_Number;

import java.util.Scanner;

public class MenuDrivenProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- MENU ---");
        System.out.println("1. Check Even/Odd");
        System.out.println("2. Check Prime");
        System.out.println("3. Reverse Number");
        System.out.print("Enter your choice (1-3): ");
        int choice = sc.nextInt();

        System.out.print("Enter the target number: ");
        int num = sc.nextInt();

        switch (choice) {
            case 1:
                if (num % 2 == 0) {
                    System.out.println(num + " is Even.");
                } else {
                    System.out.println(num + " is Odd.");
                }
                break;

            case 2:
                boolean isPrime = true;
                if (num <= 1) isPrime = false;
                for (int i = 2; i <= num / 2; i++) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime) {
                    System.out.println(num + " is a Prime number.");
                } else {
                    System.out.println(num + " is not a Prime number.");
                }
                break;

            case 3:
                int temp = num;
                int reverse = 0;
                while (temp > 0) {
                    int rem = temp % 10;
                    reverse = reverse * 10 + rem;
                    temp = temp / 10;
                }
                System.out.println("Reverse of " + num + " is: " + reverse);
                break;

            default:
                System.out.println("Invalid Menu Choice!");
        }
        sc.close();
    }
}
