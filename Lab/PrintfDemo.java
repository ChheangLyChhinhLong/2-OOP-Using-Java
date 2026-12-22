public class PrintfDemo {
    public static void main(String[] args) {
        System.out.printf("%-15s %5s %8s%n", "Product", "Qty", "Price");
        System.out.println("------------------------------");
        System.out.printf("%-15s %5d $%7.2f%n", "Iced Latte", 2, 2.50);
        System.out.printf("%-15s %5d $%7.2f%n", "Green Tea", 1, 2.25);
        System.out.printf("%-15s %5d $%7.2f%n", "Croissant", 3, 1.80);
    }
}
