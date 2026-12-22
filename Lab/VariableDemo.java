public class VariableDemo {
    public static void main(String[] args) {
        int quantity;
        quantity = 3;
        double price = 2.50;
        String productName = "Apple";
        quantity = 5;
        double totalCost = quantity * price;
        System.out.printf("%s: %d units at $%.2f each. Total cost: $%.2f%n",
                productName, quantity, price, totalCost);
    }
}
