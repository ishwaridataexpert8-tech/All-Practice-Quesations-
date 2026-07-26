package Armstrong_Number;

import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Subject 1 Marks: ");
        double m1 = sc.nextDouble();
        System.out.print("Enter Subject 2 Marks: ");
        double m2 = sc.nextDouble();
        System.out.print("Enter Subject 3 Marks: ");
        double m3 = sc.nextDouble();

        double average = (m1 + m2 + m3) / 3;
        System.out.println("\n--- Result Summary ---");
        System.out.println("Student Name: " + name);
        System.out.println("Average Marks: " + average);

        // Grade calculation logic
        if (average > 75) {
            System.out.println("Grade: A");
        } else if (average >= 60 && average <= 75) {
            System.out.println("Grade: B");
        } else if (average >= 40 && average < 60) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: Fail");
        }
        sc.close();
    }
}
