// Problem : Program that Reverse only the words of the Sentence

import java.util.Scanner;

public class ReverseEachWord {
    public static String reverseEachWord(String text) {

        StringBuilder text2 = new StringBuilder();
        int previousSpace = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == 32 || i == text.length() - 1) {

                int space = i;

                if (space == text.length() - 1) {
                    space++;
                }

                StringBuilder text1 = new StringBuilder(text.substring(previousSpace, space));

                text1.reverse();

                if (i != text.length() - 1) {
                    text2.append(text1 + " ");
                }

                else {
                    text2.append(text1);
                }

                previousSpace = space + 1;

            }
        }

        text = text2.toString();

        return text;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input : ");
        String input = sc.nextLine();

        System.out.print("Output : " + reverseEachWord(input));

        sc.close();
    }
}
