import java.util.Scanner;

public class ProductStrings {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product Name: ");
        String productName = sc.next();

        // replace() removes unwanted characters.
        // Replace underscore and # with spaces.
        String  replaceName = productName.replace("_", " ");
        System.out.println("Replace special char: " + replaceName);

        String  replaceName2 = productName.replace("#", " ");
        System.out.println("Replace special char: " + replaceName2);

        // trim() removes leading and trailing spaces.
        String trimName = productName.trim();
        System.out.println("TrimName: " + trimName) ;

        // substring() extracts the first character.
        String substringName = productName.substring(0,1);
        System.out.println("Substring Name: " + substringName) ;

        // toUpperCase() converts the first complete to uppercase.
        String toUpperName = productName.toUpperCase();
        System.out.println("To Upper name: " + toUpperName);

        // // toLowerCase() converts the complete string to lowercase.
        String toLowerName = productName.toLowerCase();
        System.out.println("To Lower name: " + toLowerName);






    }
}
