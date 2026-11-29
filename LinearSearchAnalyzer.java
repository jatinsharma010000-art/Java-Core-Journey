// Problem : find the target & number of times it's appear ..

import java.util.Scanner;

public class LinearSearchAnalyzer {

    public static int findFirstIndex(int[] arr, int target) {
        int t = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                t = i;
                break;
            }
        }

        return t;

    }

    public static int countOccurrences(int[] arr, int target) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                count++;
            }
        }

        return count;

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

        System.out.print("target : ");
        int target = sc.nextInt();

        if (findFirstIndex(number, target) != -1) {
            System.out.print("your target is at the Index : " + findFirstIndex(number, target) + " & Appered "
                    + countOccurrences(number, target) + " times");
        }

        else {
            System.out.print("Target not found");
        }

        sc.close();

    }
}
