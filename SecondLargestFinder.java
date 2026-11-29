// Problem : find the second largest number ..

import java.util.Scanner;

public class SecondLargestFinder {

    public static int findSecondLargest(int[] arr) {

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            }

            else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }

        return secondLargest;

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Array size : ");
        int arraySize = sc.nextInt();

        while (arraySize < 2) {
            System.out.println("Invalid Array Size | Try again");

            System.out.print("Enter the Array size : ");
            arraySize = sc.nextInt();
        }

        int[] number = new int[arraySize];

        System.out.print("Enter the Array Element : ");
        for (int i = 0; i < arraySize; i++) {
            number[i] = sc.nextInt();
        }

        int secondLargest = findSecondLargest(number);

        if (secondLargest != Integer.MIN_VALUE) {
            System.out.print("The second largest number is " + secondLargest);
        }

        else {
            System.out.print("No distinct second largest element exists.");
        }

        sc.close();
    }
}
