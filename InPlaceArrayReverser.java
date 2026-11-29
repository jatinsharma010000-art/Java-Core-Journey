// Problem : Reverse the array

import java.util.Arrays;
import java.util.Scanner;

public class InPlaceArrayReverser {

    public static void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;

        }

        for (int reverseArray : arr) {
            System.out.print(reverseArray + " ");
        }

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

        System.out.println(Arrays.toString(number));
        reverseArray(number);
        System.out.println(Arrays.toString(number));

        sc.close();

    }
}
