package lr3;

import java.util.Scanner;

public class Example8 {
    public static boolean isVowel(char letter) {
        return "AEIOUaeiou".indexOf(letter) != -1;
    }

    public static void main(String[] args) {
        Scanner id = new Scanner(System.in);

        char[] letters = new char[10];

        char letter = 'A';

        int index = 0;
        while (index < letters.length) {
            if (!isVowel(letter)) {
                letters[index] = letter;
                index++;
            }
            letter++;
        }

        System.out.println("Заполненный массив: ");
        for (int k = 0; k < letters.length; k++) {
            System.out.print(letters[k] + " ");
        }
    }
}
