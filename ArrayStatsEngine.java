// Problem : find the max , min & average of the array ..

import java.util.Scanner;

public class ArrayStatsEngine {

    public static int findMax(int[] arr) {
        int max = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }

    public static int findMin(int[] arr) {
        int min = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        return min;
    }

    public static double calculateAverage(int[] arr) {
        double average = 0.0;
        double totalSum = 0.0;

        for (int i = 0; i < arr.length; i++) {
            totalSum += arr[i];
        }

        average = totalSum / arr.length;
        return average;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Array size : ");
        int arraySize = sc.nextInt();

        while (arraySize <= 0) {
            System.out.println("Invalid Array Size | Try again");

            System.out.print("Enter the Array size : ");
            arraySize = sc.nextInt();
        }

        int[] number = new int[arraySize];

        System.out.print("Enter the Array Element : ");
        for (int i = 0; i < arraySize; i++) {
            number[i] = sc.nextInt();
        }

        System.out.println("The Max Number is : " + findMax(number));
        System.out.println("The Min Number is : " + findMin(number));
        System.out.println("The Average is : " + calculateAverage(number));

        sc.close();

    }
}
