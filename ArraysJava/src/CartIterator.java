import java.util.ArrayList;
import java.util.Iterator;

public class CartIterator {

    public static void main(String[] args){

        // Create an ArrayList to store shopping cart items.
        ArrayList<String> productName = new ArrayList<>();

        productName.add("LAptop");
        productName.add("Mobile");
        productName.add("HeadPhone");
        productName.add("PC");

        // Display original shopping cart items.
        System.out.println("===== ORIGINAL SHOPPING CART =====");

        System.out.println(productName);

        Iterator<String> iterator = productName.iterator();

        System.out.println("\n===== TRAVERSING USING ITERATOR =====");

        // hasNext() checks whether another element is available.
        while(iterator.hasNext()){

            // next() retrieves the next element.
            String name = iterator.next();


            System.out.print(name);

            // Remove Headphones safely using iterator.remove().
            if (name.equals("HeadPhone")) {

                iterator.remove();

                System.out.println("Headphones removed from cart.");
            }
        }

        System.out.println("\n===== CART AFTER REMOVAL =====");

        System.out.println(productName);

        // Traverse the updated ArrayList using enhanced for-each.
        System.out.println("\n===== TRAVERSING USING FOR-EACH =====");

        for(String product : productName){
            System.out.println(product);
        }
        // Display total number of items remaining.
        System.out.println("\nTotal items in cart: " + productName.size());
    }
}

/*
 ITERATOR VS ENHANCED FOR-EACH LOOP:

 1. Iterator:
    - Used to traverse a collection one element at a time.
    - Provides hasNext() and next() methods.
    - Allows safe removal of elements during iteration
      using iterator.remove().
    - Use Iterator when you need to remove elements
      while traversing a collection.

 2. Enhanced For-Each Loop:
    - Provides a simple way to traverse collections.
    - Does not require index or iterator management.
    - Makes code shorter and easier to read.
    - Best when you only need to read or display elements.
    - Do not structurally modify the collection directly
      while using a for-each loop.

 CONCLUSION:
 Use Iterator when removing elements during traversal.
 Use enhanced for-each when simply reading or displaying data.
*/