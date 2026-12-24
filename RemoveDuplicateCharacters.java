// PRogram : Program that remove all the duplicate from the words

import java.util.Scanner;

public class RemoveDuplicateCharacters {

    public static String removeDuplicateCharacter(String text) {

        StringBuilder text1 = new StringBuilder(text);

        for (int i = 0; i < text1.length(); i++) {
            for (int j = text1.length() - 1; j > i; j--) {
                if (text1.charAt(i) == text1.charAt(j)) {
                    text1.deleteCharAt(j);
                }
            }
        }

        text = text1.toString();
        return text;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input : ");
        String input = sc.nextLine();

        System.out.print("Output : " + removeDuplicateCharacter(input));

        sc.close();

    }
}
