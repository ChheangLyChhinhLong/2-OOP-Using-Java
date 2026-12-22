public class CoffeeReceipt {
    public static void main(String[] args) {
        System.out.println("****************************************");
        System.out.println("          SUNRISE COFFEE SHOP           ");
        System.out.println("       Tel: 012-345-678 | Branch 01     ");
        System.out.println("****************************************");
        System.out.printf("%-18s %4s %7s %8s%n", "Item", "Qty", "Price", "Amount");
        System.out.println("----------------------------------------");
        System.out.printf("%-18s %4d %7.2f %8.2f%n", "Iced Americano", 2, 2.00, 4.00);
        System.out.printf("%-18s %4d %7.2f %8.2f%n", "Caramel Latte", 1, 2.75, 2.75);
        System.out.printf("%-18s %4d %7.2f %8.2f%n", "Butter Croissant", 2, 1.50, 3.00);
        System.out.println("----------------------------------------");
        System.out.printf("%-30s $%8.2f%n", "Subtotal:", 9.75);
        System.out.printf("%-30s $%8.2f%n", "VAT (10%):", 0.98);
        System.out.printf("%-30s $%8.2f%n", "GRAND TOTAL:", 10.73);
        System.out.println("****************************************");
        System.out.println("      Thank you! See you again!         ");
    }
}
