import java.util.Scanner;

public class ProductStrings {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product Name: ");
        String productName = sc.nextLine();

        // trim() removes leading and trailing spaces.
        productName = productName.trim();

        // replace() removes unwanted characters.
        // Replace underscore and # with spaces.
        productName = productName.replace("_", " ");
        productName = productName.replace("#", " ");


        // toUpperCase() converts the first complete to uppercase.
        productName = productName.toUpperCase();

        // substring() extracts the first character.
        String firstLetter = productName.substring(0, 1);

        // toUpperCase() converts the first character to uppercase.
        firstLetter = firstLetter.toUpperCase();

        // substring(1) extracts the remaining characters.
        String remainingLetters = productName.substring(1);

        // Combine the uppercase first letter and remaining letters.
        String formattedName = firstLetter + remainingLetters;

        // length() returns the number of characters in the string.
        int nameLength = formattedName.length();

        // Display formatted product name and its length.
        System.out.println("Formatted Product Name: " + formattedName);
        System.out.println("Product Name Length: " + nameLength);

        sc.close();










    }
}
