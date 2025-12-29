package lr3;

import java.util.Scanner;

public class Example4Version2 {

    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите первое число");

        int firstNum = in.nextInt();

        System.out.println("Введите второе число");

        int secondNum = in.nextInt() ;

        while(firstNum<=secondNum){

            System.out.println(firstNum + " ");

            firstNum ++;

        }


    }
}
