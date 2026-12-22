import java.util.Scanner;

/**
 * A two-item coffee shop POS calculator.
 *
 * @author ChhinhLong ChheangLy
 * @version 1.0
 */
public class Lab04_PosV1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double VAT_RATE = 0.10;
        final int KHR_EXCHANGE_RATE = 4100;

        System.out.print("Item 1 Name: ");
        String item1 = sc.nextLine();
        System.out.print("Item 1 Price: ");
        double price1 = sc.nextDouble();
        System.out.print("Item 1 Qty: ");
        int qty1 = sc.nextInt();

        sc.nextLine();
        System.out.print("Item 2 Name: ");
        String item2 = sc.nextLine();
        System.out.print("Item 2 Price: ");
        double price2 = sc.nextDouble();
        System.out.print("Item 2 Qty: ");
        int qty2 = sc.nextInt();

        System.out.print("Discount (%): ");
        double discountPercent = sc.nextDouble();
        System.out.print("Cash Paid ($): ");
        double cashPaid = sc.nextDouble();

        double item1Total = price1 * qty1;
        double item2Total = price2 * qty2;
        double subtotal = item1Total + item2Total;
        double discount = subtotal * discountPercent / 100.0;
        double vat = (subtotal - discount) * VAT_RATE;
        double grandTotal = subtotal - discount + vat;
        double changeUsd = cashPaid - grandTotal;

        long changeKhr = Math.round((changeUsd * KHR_EXCHANGE_RATE) / 100.0) * 100;

        System.out.println("------------------------------------------");
        System.out.printf("%-16s %2d x $%.2f = $%.2f%n",
                item1, qty1, price1, item1Total);
        System.out.printf("%-16s %2d x $%.2f = $%.2f%n",
                item2, qty2, price2, item2Total);
        System.out.println("------------------------------------------");
        System.out.printf("%-28s : $%.2f%n", "Subtotal", subtotal);
        System.out.printf("%-28s : -$%.2f%n",
                "Discount (" + discountPercent + "%)", discount);
        System.out.printf("%-28s : $%.2f%n", "VAT (10%)", vat);
        System.out.printf("%-28s : $%.2f%n", "GRAND TOTAL", grandTotal);
        System.out.printf("%-28s : $%.2f%n", "Cash Paid", cashPaid);
        System.out.printf("%-28s : $%.2f%n", "Change (USD)", changeUsd);
        System.out.printf("%-28s : %,d KHR%n", "Change (KHR)", changeKhr);

        sc.close();
    }
}
