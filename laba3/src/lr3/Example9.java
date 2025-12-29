package lr3;

import java.util.*;

public class Example9 {
    static void main(String[] args) {
        Scanner id = new Scanner(System.in);


        System.out.println("Введите размер массива");
        int size = id.nextInt();
        System.out.println("Введите диапазон рандома для чисел массива");
        int rndBounds = id.nextInt();

        int[] numbers = new int[size];

        Random rnd = new Random();

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rnd.nextInt(rndBounds);

        }

        int min = numbers[0];
        ArrayList<Integer> minIndexes = new ArrayList<>();

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
                minIndexes.clear();
                minIndexes.add(i);
            } else if (numbers[i] == min) {
                minIndexes.add(i);
            }
        }
        System.out.println("Массив целиком:" );
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]+ " ");

        }

        System.out.println("Минимальный элемент массива: " + min);
        System.out.print("Индексы минимальных элементов: ");
        for (int index : minIndexes) {
            System.out.print(index + " ");
        }

    }
}
