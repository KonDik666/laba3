package lr3;

import java.util.Arrays;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Example10 {
    static void main(String[] args) {
        Scanner id = new Scanner(System.in);


        System.out.println("Введите размер массива");
        int size = id.nextInt();


        int[] numbers = new int[size];

        Random rnd = new Random();

        System.out.println("Изначальный массив: ");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rnd.nextInt(100);
            System.out.println(numbers[i] + " ");

        }
        numbers = IntStream.of(numbers).boxed().sorted((a, b) -> b - a).mapToInt(Integer::intValue).toArray();

        System.out.println("Отсортированный массив: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i] + " ");

        }


    }
}
