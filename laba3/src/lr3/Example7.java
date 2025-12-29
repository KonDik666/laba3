package lr3;

import java.util.Scanner;

public class Example7 {
    static void main(String[] args) {
        Scanner id = new Scanner(System.in);


        System.out.println("Введите размер массива (по умолчанию 10)");

        int size = id.nextInt();

        char[] letters = new char[size];
        char letter = 'a';
        int i=0;
        while (i < letters.length) {
            letters[i] = letter;
            letter+=2;
            i++;
        }

        System.out.println("Заполненный массив в обычном порядке: ");

        for(int k = 0; k < letters.length; k++){
            System.out.println(letters[k] + " ");
        }

        System.out.println("Заполненный массив в обратном порядке: ");

        for(int k = letters.length-1; k >= 0; k--){
            System.out.println(letters[k] + " ");
        }


    }

}
