package Armstrong_Number;

import java.util.Scanner;

public class ProductBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product Name: ");
        String productName = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter Price per item: ");
        double price = sc.nextDouble();

        double totalBill = quantity * price;
        double finalAmount = totalBill;

        // Apply 10% discount if bill crosses 5000
        if (totalBill > 5000) {
            double discount = totalBill * 0.10;
            finalAmount = totalBill - discount;
            System.out.println("10% Discount Applied!");
        }

        System.out.println("\nProduct: " + productName);
        System.out.println("Original Bill: ₹" + totalBill);
        System.out.println("Final Amount to Pay: ₹" + finalAmount);
        sc.close();
    }
}
