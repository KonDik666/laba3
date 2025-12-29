package lr3;

import java.util.Scanner;

public class Example1  {
    static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("Введите число дня недели, от 1 до 7");

        int dayNumber = in.nextInt();
        String dayName;

        switch (dayNumber){
            case 1:
                dayName = "Понедельник";
                break;

            case 2:
                dayName = "Вторник";
                break;

            case 3:
                dayName = "Среда";
                break;

            case 4:
                dayName = "Четверг";
                break;

            case 5:
                dayName = "Пятница";
                break;

            case 6:
                dayName = "Суббота";
                break;

            case 7:
                dayName = "Воскресенье";
                break;

            default:
                dayName = "Такого дня недели не существует";
        }

        System.out.println("День недели соответсвующий вашему числу: " + dayName);

    }
}
