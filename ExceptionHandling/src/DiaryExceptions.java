import java.io.FileNotFoundException;
import java.io.FileReader;

public class DiaryExceptions {

    public static void main(String[] args){
                readFile("dairy.txt");
               arithmaticOperation();
    }

    // CHECKED EXCEPTION:
    // FileNotFoundException is checked at compile time.
    // It occurs when the requested file does not exist.
    public static void readFile(String filename){
        try {
            FileReader reader = new FileReader(filename);
        }catch(FileNotFoundException fnp){
            System.out.println("file not found");

        }
    }

    // UNCHECKED EXCEPTION:
    // ArithmeticException is an unchecked exception.
    // It occurs at runtime when dividing by zero.
    public static void arithmaticOperation(){

        try {
            int number = 10;
            int divisor = 0;

            int result = number / divisor;

            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println(
                    "Unchecked Exception: Cannot divide by zero."
            );
        }



    }
}
