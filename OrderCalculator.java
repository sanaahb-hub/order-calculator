package order.calculator;
import java.util.Scanner;
public class OrderCalculator {
        private static final double DEFAULT_DEPOSIT_RATE = 0.50; // 50%

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        printHeader();

        int itemCount = getValidInt(input, "Enter number of items: ", 1);
        double[] prices = new double[itemCount];
        double itemsSubtotal = 0.0;

        for (int i = 0; i < itemCount; i++) {
            prices[i] = getValidDouble(input, "Enter price for item #" + (i + 1) + ": ", 0.01);
            itemsSubtotal += prices[i];
        }

        double addOnUnitPrice = getValidDouble(input, "Enter add-on price per item (0 for none): ", 0.0);
        int addOnQty = 0;
        if (addOnUnitPrice > 0) {
            addOnQty = getValidInt(input, "Enter add-on quantity (0 to " + itemCount + "): ", 0);
            if (addOnQty > itemCount) {
                addOnQty = itemCount;
                System.out.println("Capped add-on quantity at " + itemCount + ".");
            }
        }
        double addOnTotal = addOnUnitPrice * addOnQty;

        double subtotal = itemsSubtotal + addOnTotal;
        double deposit = subtotal * DEFAULT_DEPOSIT_RATE;
        double remaining = subtotal - deposit;

        printSummary(prices, addOnQty, addOnTotal, subtotal, deposit, remaining);

        input.close();
    }

    private static void printHeader() {
        System.out.println("========================================");
        System.out.println("        Order & Deposit Calculator      ");
        System.out.println("========================================");
    }

    private static int getValidInt(Scanner input, String prompt, int min) {
        while (true) {
            System.out.print(prompt);
            if (input.hasNextInt()) {
                int value = input.nextInt();
                if (value >= min) {
                    return value;
                }
            } else {
                input.next();
            }
            System.out.println("Invalid input. Enter a whole number >= " + min + ".");
        }
    }

    private static double getValidDouble(Scanner input, String prompt, double min) {
        while (true) {
            System.out.print(prompt);
            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                if (value >= min) {
                    return value;
                }
            } else {
                input.next();
            }
            System.out.println("Invalid input. Enter a number >= " + min + ".");
        }
    }

    private static void printSummary(
            double[] prices,
            int addOnQty,
            double addOnTotal,
            double subtotal,
            double deposit,
            double remaining
    ) {
        System.out.println("\n========================================");
        System.out.println("             ORDER SUMMARY              ");
        System.out.println("========================================");
        System.out.printf("Items count: %d%n", prices.length);
        for (int i = 0; i < prices.length; i++) {
            System.out.printf("  Item #%d: %.2f%n", i + 1, prices[i]);
        }
        if (addOnTotal > 0) {
            System.out.printf("Add-ons (%d): %.2f%n", addOnQty, addOnTotal);
        }
        System.out.println("----------------------------------------");
        System.out.printf("Subtotal:          %.2f%n", subtotal);
        System.out.printf("Deposit (50%%):     %.2f%n", deposit);
        System.out.printf("Remaining balance: %.2f%n", remaining);
        System.out.println("========================================");
    }
}