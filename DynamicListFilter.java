// Problem : building list filter that calculate the sum & filter out all the even number ..

import java.util.ArrayList;
import java.util.Scanner;

public class DynamicListFilter {

    static int calculateSum(ArrayList<Integer> list) {

        int sum = 0;
        for (int arr : list) {
            sum += arr;
        }

        return sum;

    }

    static ArrayList<Integer> filterEvens(ArrayList<Integer> list) {
        ArrayList<Integer> onlyEven = new ArrayList<>();

        for (int num : list) {
            if (num % 2 == 0)
                onlyEven.add(num);
        }

        return onlyEven;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Number : ");
        int number = sc.nextInt();

        while (number != -1) {

            list.add(number);
            System.out.print("Next Number : ");
            number = sc.nextInt();

        }

        System.out.println(list);
        System.out.println("The Total Sum Is : " + calculateSum(list));
        System.out.print("Only Even Number " + filterEvens(list));

        sc.close();

    }

}
