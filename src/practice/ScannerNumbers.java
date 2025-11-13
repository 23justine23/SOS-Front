package practice;

import java.sql.SQLOutput;
import java.util.Scanner;

public class ScannerNumbers {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int firstNumber = scanner.nextInt();

        System.out.print("Enter second number: ");
        int secondNumber = scanner.nextInt();

        System.out.print("Enter third number: ");
        int thirdNumber = scanner.nextInt();

        int sum = firstNumber + secondNumber + thirdNumber;
        int difference = firstNumber - secondNumber - thirdNumber;
        int product = firstNumber * secondNumber * thirdNumber;
        int quotient = firstNumber / secondNumber / thirdNumber;
        int remainder = firstNumber % secondNumber % thirdNumber;

        System.out.println("\nResult:\n" + "sum of " + firstNumber +" + "+ secondNumber + " + " + thirdNumber +" is equals to " + sum +  "\n" +
                              "difference of " + firstNumber + " - " + secondNumber + " - " + thirdNumber + " is equals to " + difference +  "\n" +
                               "product of " + firstNumber + "*" + secondNumber + " * "+ thirdNumber +" is equals to  " + product +   "\n" +
                                "quotient of " + firstNumber + "/" + secondNumber + "/" + thirdNumber +" is equals to  " +  quotient +"\n" +
                                 "remainder of " + firstNumber + " % "+ secondNumber + " % " + thirdNumber + " is equal to " + remainder);
    }

    private void  getSumAndDiff(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int firstNumber = scanner.nextInt();

        System.out.print("Enter second number: ");
        int secondNumber = scanner.nextInt();

        System.out.println("\nOutput:\n" + firstNumber + " + " + secondNumber + " = " + (firstNumber + secondNumber) + "\n" +
                firstNumber + " - " + secondNumber + " = " + (firstNumber - secondNumber));
    }

}

