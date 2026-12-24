// Problem : Program that check whether the Word / sentence is Palindrome or not .. 

import java.util.Scanner;

public class PalindromeChecker {

    public static boolean IsPalindrome(String text) {

        String newText = text.replace(" ", "").toLowerCase();

        int left = 0;
        int right = newText.length() - 1;

        while (left < right) {

            if (newText.charAt(left) != newText.charAt(right)) {
                return false;
            }

            left++;
            right--;

        }

        return true;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input :");
        String Input = sc.nextLine();

        if (IsPalindrome(Input)) {
            System.out.print("Yes it's Palindrome");
        }

        else {
            System.out.print("Not Palindrome");
        }

        sc.close();

    }
}
