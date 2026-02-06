package LAB2TASKS;

import java.util.Scanner;

public class TASK1INVOICE {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        String choice;
        double subtotal = 0;
        while (true){
            do {
                System.out.print("Enter items (first item’s name and then price, e.g. Chips 50):  ");
                String item_w_price = s.nextLine();
                int i = item_w_price.length()-1;
                while (i>=0 && Character.isDigit(item_w_price.charAt(i))){
                    i--;
                }
                double price = Double.parseDouble(item_w_price.substring(i+1));
                subtotal += price;
                System.out.print("Add more items? Press Y for yes, N for no: ");
                choice = s.nextLine();
            }while(choice.equalsIgnoreCase("Y"));

            System.out.println("\n\tSubtotal = " + subtotal);
            System.out.println("\tDiscount Percent = 10%");
            double discount = 0.1 * subtotal;
            System.out.println("\tDiscount Amount = " + discount);
            double total_b_tax = subtotal - discount;
            System.out.println("\tTotal before tax = " + total_b_tax);
            System.out.println("\tSales Tax = 5%");
            double tax = 0.05 * total_b_tax;
            double invoice_total = tax + total_b_tax;
            System.out.println("\tInvoice total = " + invoice_total);
            System.out.println("\n\tEnter y to terminate program, anything else to continue adding items: ");
            System.out.print("\tContinue(y/n): ");
            String terminate = s.nextLine();
            if (terminate.equalsIgnoreCase("y")){
                System.out.print("\n\tNow terminating program...");
                break;
            }

        }

    }
}
