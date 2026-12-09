package lab8;
import java.util.Scanner;

public class lab8 {
	public static void main(String[] args) {
        double[] myArray = getFilledArray();
        printStatisticalInfo(myArray);
    }

    public static double[] getFilledArray() {
        Scanner input = new Scanner(System.in);

        System.out.print("How many double values will you enter: ");
        int count = input.nextInt();

        while (count < 2) {
            System.out.print("Please enter a number of at least 2: ");
            count = input.nextInt();
        }

        double[] values = new double[count];

        System.out.print("Enter " + count + " double values: ");

    
        for (int i = 0; i < values.length; i++) {
            values[i] = input.nextDouble();
        }
        
        input.close();
        return values;
    }

    public static void printStatisticalInfo(double[] myArray) {
        double min = myArray[0];
        double max = myArray[0];
        double sum = 0;

        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] < min) {
                min = myArray[i];
            }

            if (myArray[i] > max) {
                max = myArray[i];
            }

            sum += myArray[i];
        }

        double average = sum / myArray.length;

        int aboveAverage = 0;
        int belowAverage = 0;
        int equalAverage = 0;
        double sumOfSquares = 0;

      
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] > average) {
                aboveAverage++;
            } else if (myArray[i] < average) {
                belowAverage++;
            } else {
                equalAverage++;
            }

            sumOfSquares += Math.pow(myArray[i] - average, 2);
        }

        double sampleVariance = sumOfSquares / (myArray.length - 1);
        double standardDeviation = Math.sqrt(sampleVariance);

        System.out.println("The min is " + min);
        System.out.println("The max is " + max);
        System.out.println("The average is " + average);

        System.out.println("Total of " + aboveAverage
                + " number(s) above average.");
        System.out.println("Total of " + belowAverage
                + " number(s) below average.");
        System.out.println("Total of " + equalAverage
                + " number(s) equaling average.");

        System.out.println("Sum of squares (SS) is " + sumOfSquares);
        System.out.printf("Sample variance is %.3f.%n", sampleVariance);
        System.out.printf("Standard deviation or s is %.3f.%n",
                standardDeviation);
    }
    
}


