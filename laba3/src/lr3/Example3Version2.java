package lr3;

import java.util.Scanner;

public class Example3Version2 {

    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int firstNum = 0;
        int secondNum = 1;
        int fibonachiNum;

        System.out.println("Введите количество чисел в последовательности");

        int fibonachiLength = in.nextInt();

        int i = 0;
        while(i <= fibonachiLength){
            fibonachiNum = firstNum+secondNum;

            System.out.print(fibonachiNum + " ");

            firstNum = secondNum;
            secondNum = fibonachiNum;
            i++;
        }


    }
}
