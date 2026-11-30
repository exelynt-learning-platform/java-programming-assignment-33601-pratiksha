import java.util.Scanner;

public class AgeCheck {

    // throws declares that this method may throw
    // an InvalidAgeException to its calling method.
    public static void ageCheck(int age) throws InvalidAgeException{
        if(age <0 || age > 120){
            throw new InvalidAgeException(
                    "Invalid age! Age must be between 0 and 120."
            );
        }
        System.out.print("Valid age" + age);
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age");
        int age = sc.nextInt();

        try{
            ageCheck(age);
        }catch(InvalidAgeException e){
            // Catch and handle the custom checked exception.
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Age verification completed.");

        sc.close();
    }
}
