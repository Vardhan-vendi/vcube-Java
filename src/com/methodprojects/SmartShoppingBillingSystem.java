
package com.methodprojects;

import java.util.Scanner;

enum Products {
    Pencil, Notebook, Pen, Eraser
}

public class SmartShoppingBillingSystem {

    static Scanner sc = new Scanner(System.in);

    static int[] price = { 5, 40, 10, 5 };
    static int[] quantities = new int[Products.values().length];

    static void displayProducts() {
        System.out.println("""
                Available items
                ===============
                1. Pencil
                2. Notebook
                3. Pen
                4. Eraser
                """);
    }

    static void setQuantity() {
        for (int i = 0; i < quantities.length; i++) {
            System.out.print("Enter the quantity of "
                    + Products.values()[i] + " --> ");

            quantities[i] = sc.nextInt();
            System.out.println();
        }
    }

    static int calculateTotal() {
        int total_bill = 0;

        for (int i = 0; i < price.length; i++) {
            total_bill += price[i] * quantities[i];
        }

        return total_bill;
    }

    static double calculateDiscount(int total_bill, double discount) {
        return total_bill * (discount / 100);
    }

    static double calculateGST(double amount, double gst) {
        return amount * (gst / 100);
    }

    static double calculateFinalBill(
            int total_bill,
            double discount_amount,
            double gst_amount) {

        return total_bill + gst_amount - discount_amount;
    }

    static void printBill(
            double total_bill,
            double discount,
            double gst_amount,
            double gst,
            double finalAmount) {

        System.out.println("Products, Quantities and Price");

        for (int i = 0; i < quantities.length; i++) {
            System.out.println(
                    Products.values()[i] + " - "
                    + quantities[i] + " ---> "
                    + quantities[i] * price[i]);
        }

        System.out.println("Total bill   : " + total_bill);
        System.out.println("Discount     : " + discount);
        System.out.println("GST          : " + gst_amount + " (" + gst + "%)");
        System.out.println("Final amount : " + finalAmount);
    }

    public static void main(String[] args) {

        System.out.println("Welcome to the Smart Shopping Billing System");
        System.out.println("***********************************************");

        int shopping = 1;

        while (shopping == 1) {

            displayProducts();

            System.out.println("""
                    Choose the option
                    -----------------
                    1. Select the products
                    2. Exit
                    """);

            int option = sc.nextInt();

            switch (option) {

                case 1: {
                    setQuantity();

                    int total_bill = calculateTotal();

                    System.out.println("Enter the discount:");
                    double discount = sc.nextDouble();

                    double discount_amount =
                            calculateDiscount(total_bill, discount);

                    double taxableAmount =
                            total_bill - discount_amount;

                    System.out.println("Enter the GST:");
                    double gst = sc.nextDouble();

                    double gst_amount =
                            calculateGST(taxableAmount, gst);

                    double final_bill =
                            calculateFinalBill(
                                    total_bill,
                                    discount_amount,
                                    gst_amount);

                    printBill(
                            total_bill,
                            discount_amount,
                            gst_amount,
                            gst,
                            final_bill);

                    break;
                }

                case 2:
                    shopping = 0;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        System.out.println("******* THANK YOU FOR SHOPPING *******");
        sc.close();
    }
}
