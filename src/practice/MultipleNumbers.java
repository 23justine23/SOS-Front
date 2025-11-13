package practice;


import java.util.Scanner;

public class MultipleNumbers {
    public static void main(String[] args) {

        java.util.Scanner scanner = new Scanner(System.in);

        System.out.print("Enter firstnumber: ");
        int firstnumber = scanner.nextInt();

        System.out.print("Enter secondnumber: ");
        int secondnumber  = scanner.nextInt();

        System.out.print("Enter thirdnumber: ");
        int thirdnumber = scanner.nextInt();

        //display(firstnumber + secondnumber + thirdnumber)

        System.out.println(firstnumber +"*" + secondnumber + "*" + thirdnumber + "="+(firstnumber * secondnumber * thirdnumber));



    }
}
