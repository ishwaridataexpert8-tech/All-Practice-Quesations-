package Armstrong_Number;

import java.util.Scanner;

public class LoanEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter monthly salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter age: ");
        int age = sc.nextInt();

        // Validating criteria using logical AND (&&)
        if (salary > 25000 && age >= 21 && age <= 60) {
            System.out.println("Status: Eligible for Loan");
        } else {
            System.out.println("Status: Not Eligible for Loan");
        }
        sc.close();
    }
}
