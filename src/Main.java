import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Random rnd = new Random();
        Scanner in = new Scanner(System.in);

        // task 1
        int[] dataPoints = new int[100];

        // task 2
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        // task 3
        for (int dataPoint : dataPoints) {
            System.out.print(dataPoint + " | ");
        }

        // task 4
        int sum = 0;
        for (int dataPoint : dataPoints) {
            sum += dataPoint;
        }
        System.out.println("\n The sum of all data points is: " + sum + "\n The average of all data points is: " + sum / dataPoints.length);

        // task 5
        int userVal = SafeInput.getRangedInt(in, "Enter a number", 1, 100);

        // task 6
        int count = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userVal) {
                count++;
            }
        }
        System.out.println("The value " + userVal + " appears " + count + " times in the array");

        // task 7
        userVal = SafeInput.getRangedInt(in, "Enter a number", 1, 100);
        boolean exists = false;
        int index = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userVal) {
                exists = true;
                break;
            }
            index++;
        }
        if (exists) {
            System.out.println("The value " + userVal + " was found at index: " + index);
        } else {
            System.out.println("Value " + userVal + " not found in array");
        }

        // task 8
        int max = dataPoints[0], min = dataPoints[0];
        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            } else if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
        }
        System.out.println("\nThe maximum value in the array is: " + max + "\nThe minimum value in the array is: " + min);

        // task 9
        System.out.println("The average value of dataPoints array is: " + getAverage(dataPoints));
    }
    public static double getAverage(int[] values) {
        double sum = 0;
        for (int value : values) {
            sum += value;
        }
        return sum / values.length;
    }
}
