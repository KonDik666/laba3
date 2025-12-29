package lr3;

import java.util.Scanner;

public class Example4 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите первое число");

        int firstNum = in.nextInt();

        System.out.println("Введите второе число");

        int secondNum = in.nextInt() ;

        for(int i=firstNum; i<=secondNum; i++){

            System.out.println(firstNum + " ");
            firstNum ++;

        }

    }
}
