package lr3;

import java.util.Scanner;

public class Example2Version2 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите день недели");

        String dayName = in.nextLine();

        dayName = dayName.toLowerCase();
        int dayNumber;


        if(dayName.equals("понедельник")){
            dayNumber = 1;
        }
        else if(dayName.equals("вторник")){
            dayNumber = 2;
        }
        else if(dayName.equals("среда")){
            dayNumber = 3;
        }
        else if(dayName.equals("четверг")){
            dayNumber = 4;
        }
        else if(dayName.equals("пятница")){
            dayNumber = 5;
        }
        else if(dayName.equals("суббота")){
            dayNumber = 6;
        }
        else if(dayName.equals("воскресенье")){
            dayNumber = 7;
        }
        else{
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
