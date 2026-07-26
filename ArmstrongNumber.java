package Armstrong_Number;

import java.util.Scanner;

public class ArmstrongNumber {

    // Method to check if a number is an Armstrong number
    public static boolean isArmstrong(int num) {
        int originalNum = num;
        int cubeSum = 0;
        
        while (num > 0) {
            int digit = num % 10;
            cubeSum += (digit * digit * digit); // Cubing each digit
            num = num / 10;
        }
        
        return originalNum == cubeSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check: ");
        int number = sc.nextInt();

        if (isArmstrong(number)) {
            System.out.println(number + " is an Armstrong number.");
        } else {
            System.out.println(number + " is NOT an Armstrong number.");
        }
        sc.close();
    }
}
