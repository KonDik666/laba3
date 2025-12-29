package lr3;

import java.util.Scanner;

public class Example5 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите количество суммирующихся чисел");

        int sumCount = in.nextInt();

        System.out.println("Далее приведена последовательность из " + sumCount + " чисел делящихся на 5 с остатком 2 и делящихся на 3 с остатком 1: ");
        int sumNumbs = 0;

        int numbers=0;

        for(int i =0; i<sumCount; i++){

            if(numbers%5==2 || numbers%3==1){
                System.out.println(numbers + " ");
                sumNumbs += numbers;
            }
            else{
                i--;
            }
            numbers++;
        }
        System.out.println("Сумма чисел данной последовательности равна: "+ sumNumbs);
    }
}
