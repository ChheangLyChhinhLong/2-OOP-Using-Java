/**
 * Prints a formatted coffee shop receipt with discount, VAT and KHR total.
 *
 * @author ChhinhLong ChheangLy
 * @version 1.0
 */
public class Lab02_FullReceipt {
    public static void main(String[] args) {
        String border = "==============================================";
        String divider = "----------------------------------------------";

        System.out.println(border);
        System.out.println("           SUNRISE COFFEE & BAKERY            ");
        System.out.println("       Invoice: #INV-001 | Cashier: Lina      ");
        System.out.println(border);

        System.out.printf("%-3s %-16s %5s %8s %9s%n", "No", "Item", "Qty", "Price", "Total");
        System.out.println(divider);

        System.out.printf("%-3d %-16s %5d $%7.2f $%8.2f%n", 1, "Iced Latte", 2, 2.50, 5.00);
        System.out.printf("%-3d %-16s %5d $%7.2f $%8.2f%n", 2, "Matcha Frappe", 1, 3.25, 3.25);
        System.out.printf("%-3d %-16s %5d $%7.2f $%8.2f%n", 3, "Cheese Cake", 1, 3.50, 3.50);
        System.out.printf("%-3d %-16s %5d $%7.2f $%8.2f%n", 4, "Mineral Water", 2, 0.50, 1.00);
        System.out.println(divider);

        System.out.printf("%-35s $%8.2f%n", "Subtotal:", 12.75);
        System.out.printf("%-34s -$%8.2f%n", "Discount (10%):", 1.28);
        System.out.printf("%-35s $%8.2f%n", "VAT (10%):", 1.15);
        System.out.printf("%-35s $%8.2f%n", "GRAND TOTAL (USD):", 12.62);
        System.out.printf("%-31s %,d KHR%n", "GRAND TOTAL (KHR):", 51742);
        System.out.println(border);

        System.out.println("Note: \"No Sugar\" is free!");
    }
}