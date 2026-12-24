// Problem : Program that counts character .. 

import java.util.Scanner;

public class CharacterBreakdownCounter {

    public static void characterBreakdown(String text) {

        String text1 = text.toLowerCase();

        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;
        int specialCharacters = 0;

        for (int i = 0; i < text1.length(); i++) {

            if (text1.charAt(i) >= 97 && text1.charAt(i) <= 122) {
                if (text1.charAt(i) == 'a' || text1.charAt(i) == 'e' || text1.charAt(i) == 'i' || text1.charAt(i) == 'o'
                        || text1.charAt(i) == 'u') {
                    vowels++;
                }

                else {
                    consonants++;
                }
            }

            else if (text1.charAt(i) >= 48 && text1.charAt(i) <= 57) {
                digits++;
            }

            else if (text1.charAt(i) == 32) {
                spaces++;
            }

            else {
                specialCharacters++;
            }
        }

        System.out.println("vowels : " + vowels);
        System.out.println("consonants : " + consonants);
        System.out.println("digits : " + digits);
        System.out.println("spaces : " + spaces);
        System.out.println("specialCharacters : " + specialCharacters);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input : ");
        String Input = sc.nextLine();

        characterBreakdown(Input);

        sc.close();

    }
}
