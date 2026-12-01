import java.util.Scanner;

public class StoreSales2D {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of stores");
        int stores = sc.nextInt();

        System.out.print("Enter number of days");
        int days = sc.nextInt();

        if(stores <= 0 || days <= 0){
            System.out.println("Enter valid store number and days");
            sc.close();
            return;
        }

        // 2D array declaration and initialization.
        // Rows represent stores and columns represent days.
        double[][] sales = new double[stores][days];

        // Read sales data for each store and day.
        for(int i=0;i<stores;i++){

            System.out.println("Enter sales per stores:" + (i+1));
            for (int j = 0; j < days; j++) {

                System.out.print("Day " + (j + 1) + ": ");

                // Store sales at the specified row and column.
                sales[i][j] = sc.nextDouble();
            }

        }

        System.out.println("\n========== STORE SALES REPORT ==========");

        // Print table header.
        System.out.printf("%-15s", "Store");

        for (int j = 0; j < days; j++) {
            System.out.printf("%-12s", "Day " + (j + 1));
        }

        System.out.println();

        // Print sales data using nested loops.
        for (int i = 0; i < stores; i++) {

            // Print store name.
            System.out.printf("%-15s", "Store " + (i + 1));

            // Access each day's sales for the current store.
            for (int j = 0; j < days; j++) {

                System.out.printf("%-12.2f", sales[i][j]);
            }

            System.out.println();
        }

        // Close Scanner.
        sc.close();

    }
}
