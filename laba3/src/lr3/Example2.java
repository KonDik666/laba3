package lr3;

import java.util.Scanner;

public class Example2 {
    static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("Введите день недели");

        String dayName = in.nextLine();

        dayName = dayName.toLowerCase();
        int dayNumber;


        switch (dayName){
            case "понедельник":
                dayNumber = 1;
                break;

            case "вторник":
                dayNumber = 2;
                break;

            case "среда":
                dayNumber = 3;
                break;

            case "четверг":
                dayNumber = 4;
                break;

            case "пятница":
                dayNumber = 5;
                break;

            case "суббота":
                dayNumber = 6;
                break;

            case "воскресенье":
                dayNumber = 7;
                break;

            default:
                dayNumber = 0;
        }

        if(dayNumber == 0){
            System.out.println("Такого дня недели не существует");
        }
        else{
            System.out.println("Число соответсвующее вашему дню недели: " + dayNumber);
        }

    }
}
