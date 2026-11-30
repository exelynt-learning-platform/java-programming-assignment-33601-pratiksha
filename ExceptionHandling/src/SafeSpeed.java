import java.util.Scanner;

public class SafeSpeed {
 public static void main(String[] args) {
     int distance;
     int time;

     Scanner sc = new Scanner(System.in);

     System.out.print("Enter distance: ");
      distance = sc.nextInt();

     System.out.print("Enter time: ");
     time = sc.nextInt();

     try {

         // Calculates integer speed using distance / time.
         // If time is zero, ArithmeticException occurs.
         int speed = distance / time;
         System.out.println("Speed is " + speed);
     } catch (ArithmeticException e) {
         // CATCH BLOCK:
         // Handles division by zero exception.
            System.out.println("Exception occured" + e);
     }
     finally {
         // FINALLY BLOCK:
         // Executes whether an exception occurs or not.
         System.out.println("in finally  block");

    }
     sc.close();
 }
}
