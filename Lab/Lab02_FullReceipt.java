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

        System.out.printf("%-3d %-16s %5d %8s %9s%n",
                1, "Iced Latte", 2, String.format("$%.2f", 2.50), String.format("$%.2f", 5.00));
        System.out.printf("%-3d %-16s %5d %8s %9s%n",
                2, "Matcha Frappe", 1, String.format("$%.2f", 3.25), String.format("$%.2f", 3.25));
        System.out.printf("%-3d %-16s %5d %8s %9s%n",
                3, "Cheese Cake", 1, String.format("$%.2f", 3.50), String.format("$%.2f", 3.50));
        System.out.printf("%-3d %-16s %5d %8s %9s%n",
                4, "Mineral Water", 2, String.format("$%.2f", 0.50), String.format("$%.2f", 1.00));
        System.out.println(divider);

        System.out.printf("%-35s %8s%n", "Subtotal:", String.format("$%.2f", 12.75));
        System.out.printf("%-35s %8s%n", "Discount (10%):", String.format("-$%.2f", 1.28));
        System.out.printf("%-35s %8s%n", "VAT (10%):", String.format("$%.2f", 1.15));
        System.out.printf("%-35s %8s%n", "GRAND TOTAL (USD):", String.format("$%.2f", 12.62));
        System.out.printf("%-35s %,d KHR%n", "GRAND TOTAL (KHR):", 51742);
        System.out.println(border);

        System.out.println("Note: \"No Sugar\" is free!");
    }
}