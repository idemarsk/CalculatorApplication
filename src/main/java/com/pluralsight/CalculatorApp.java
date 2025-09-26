package com.pluralsight;

import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {

        //create the scanner we can use it to capture

        Scanner myScanner = new Scanner (System.in);

        //present the first question
        //enter the first number

        System.out.print("Enter first number:");
        int firstNum=myScanner.nextInt();

        //present the second question
        //enter the second number

        System.out.print("Enter second number:");
        int secondNum=myScanner.nextInt();

        //eat the newline/ enter key press
        myScanner.nextLine();



        //here is where the menu would go
        /*
        Possible calculations:
           (A)dd
           (S)ubstract
           (M)ultiply
           (D)ivide
         Please select an option: M
        */
        System.out.println("Choose Calculations:");
        System.out.println("\t(A)dd");
        System.out.println("\t(S)ubtract");
        System.out.println("\t(M)ultiply");
        System.out.println("\t(D)ivide");
        System.out.print("Please select an option:");

        //store what action they chose from the menu
        String action = myScanner.nextLine();
        //make calculation. we can use +-*/

        int sum = firstNum*secondNum;

        System.out.print("the sum is " + sum );









    }
}
