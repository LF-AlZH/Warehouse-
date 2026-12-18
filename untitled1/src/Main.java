package com.itproger;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите 1 число: ");
        int num1 = scanner.nextInt();

        System.out.print("Действие: ");
        String action = scanner.nextLine();
        action = scanner.nextLine();

        System.out.print("Введите 2 число: ");
        int num2 = scanner.nextInt();

        int res;



        switch (action){
            case "+":
                res = num1 + num2;
                System.out.println("Результат: " + res );
                break;
            case "-":
                res = num1 - num2;
                System.out.println("Результат: " + res );
                break;
            case "*":
                res = num1 * num2;
                System.out.println("Результат: " + res );
                break;
            case "/":
                if ( num2 == 0){
                    System.out.println("error");
                }else {
                res = num1 / num2;
                System.out.println("Результат: " + res );
                break;}
            case "%":
                res = num1 % num2;
                System.out.println("Результат: " + res );
                break;
            default:
                System.out.println("Че то не то");
        }

    }
}