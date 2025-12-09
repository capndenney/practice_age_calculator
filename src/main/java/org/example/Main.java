package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your Age: ");
        int userAge = input.nextInt();
        if(userAge < 100) {
            int yearsLeft = 100 - userAge;
            System.out.println("You have " + yearsLeft + " years until you turn 100."); }
        else if (userAge > 99) {
            System.out.println("You have already turned 100!");
            System.out.println("Most people your age cannot work a computer.");
        } else {
            System.out.println("Please enter a valid age as a whole number.");
            //Other error handling in the future
        }

        input.close();
    }
}