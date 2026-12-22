public class EscapeDemo {
    public static void main(String[] args) {
        // \n = New line, \t = Horizontal Tab
        System.out.println("ITEM\t\tPRICE\n---------------------");
        System.out.println("Espresso\t$1.75");
        System.out.println("Cappuccino\t$2.50");

        // \" = Double quote, \\ = Backslash
        System.out.println("\nNote: \"No Sugar\" option available.");
        System.out.println("Receipt saved at: C:\\POS\\receipts\\01.txt");
    }
}
