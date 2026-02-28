import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Exception: An event that interrupts the normal flow of a program (Dividing by 0, file
        // not found, mismatch input type) Surrounded any dangerous code with a try{} block
        // try{}, catch{}, finally{}

        Scanner scanner = new Scanner(System.in);

        try{
            //System.out.println(1/0);
            System.out.println("Enter a number: ");
            int number = scanner.nextInt();
            System.out.println(number);
        }
        catch(ArithmeticException e){
            System.out.println("You cannot divide by zero");
        }
        catch(InputMismatchException e){
            System.out.println("That was not a number!");
        }
        catch(Exception e){
            // SAFETY NET (fOR THING I DON'T KNOW
            System.out.println("Something went wrong!");
        }

        finally{
            scanner.close();
            System.out.println("This always executes!");
        }


    }
}
