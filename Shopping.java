import java.util.Scanner;

public class Shopping{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        int[] itemCodes = {1, 2, 3};
        String[] itemNames = {"T-Shirt", "Jeans", "Shoes"};
        double[] itemPrices = {15.99, 29.99, 49.99};

        
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("\nEnter the number of items you want to purchase: ");
        int n = sc.nextInt();

        int[] selectedCodes = new int[n];
        int[] quantities = new int[n];

        double totalCost = 0;

        
        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter item number " + (i + 1) + ": ");
            selectedCodes[i] = sc.nextInt();

            System.out.print("Enter the quantity: ");
            quantities[i] = sc.nextInt();
        }

       
        System.out.println("\n----------------------------------------");
        System.out.println("Name: " + name);
        System.out.println("\nItem Purchased:");
        System.out.println("Item\t\tQuantity\tCost/item\tTotal cost");

        
        for (int i = 0; i < n; i++) {
            int code = selectedCodes[i] - 1;
            double itemTotal = itemPrices[code] * quantities[i];
            totalCost += itemTotal;

            System.out.printf("%-10s\t%d\t\t$%.2f\t\t$%.2f%n",
                    itemNames[code],
                    quantities[i],
                    itemPrices[code],
                    itemTotal);
        }

    
        double discountPercent = 0;

        if (n >= 3) {
            discountPercent += 5;
        }
        if (totalCost > 80.0) {
            discountPercent += 10;
        }

        double discountAmount = (discountPercent / 100) * totalCost;
        double finalAmount = totalCost - discountAmount;

        
        System.out.println("\n----------------------------------------");
        System.out.printf("Total Cost before discount: $%.2f%n", totalCost);
        System.out.println("Applied Discount: " + discountPercent + "%");
        System.out.printf("Discount Amount: -$%.2f%n", discountAmount);
        System.out.printf("Final Total Cost: $%.2f%n", finalAmount);

        sc.close();
    }
}
