// Problem : Program that toggle alphabet without touching the other character ..

import java.util.Scanner;

public class ToggleCase {

    public static StringBuilder toggleCases(StringBuilder text) {

        for (int i = 0; i < text.length(); i++) {

            if (text.charAt(i) >= 97 && text.charAt(i) <= 122) {
                char ch = (char) ((text.charAt(i)) - 32);
                text.setCharAt(i, ch);

            }

            else if (text.charAt(i) >= 65 && text.charAt(i) <= 90) {
                char ch = (char) ((text.charAt(i)) + 32);
                text.setCharAt(i, ch);
            }

            else {
                continue;
            }

        }

        return text;

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Input : ");
        StringBuilder Input = new StringBuilder(sc.nextLine());

        System.out.println("Output : " + toggleCases(Input));

        sc.close();
    }
}
