package lab6;
import java.util.Scanner;

public class lab7a {
    public static double addOrSub(double a, double b) {
          if (a >= b) {
            return a - b;
          } 
          else {
            return a + b;
          }
    }
    public static double addOrSub(double a, double b, boolean c) {
        if (c == true) {
            return a + b;
        } else {
            return a - b;
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = input.nextDouble();

        System.out.print("Enter b: ");
        double b = input.nextDouble();
        
        System.out.print("Enter c: ");
        boolean c = input.nextBoolean();

      
        double result = addOrSub(a, b ,c);

        System.out.printf("Output: %.0f%n", + result);

        input.close();
    }
}


