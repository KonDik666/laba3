package lr3;

import java.util.Scanner;

public class Example6 {
    static void main(String[] args) {
        Scanner id = new Scanner(System.in);

        System.out.println("Введите размер массива");

        int size = id.nextInt();

        if(size>0){



        int[] nums = new int[size];

        int i=0;
        int currentNumber=2;
        while (i < nums.length) {
            if (currentNumber % 5 == 2) {
                nums[i] = currentNumber;
                i++;
            }
            currentNumber++;
        }

        System.out.println("Заполненный массив: ");

        for(int k = 0; k < nums.length; k++){
            System.out.println(nums[k] + " ");
        }

        }
        else{
            System.out.println("Введено некорректное число, требуется число больше 0");
        }
    }
}
