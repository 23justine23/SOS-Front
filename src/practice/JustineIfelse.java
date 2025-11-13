package practice;

import java.util.Scanner;

public class JustineIfelse {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.println("Enter Age  : ");
        int age = s.nextInt();

        if(age >= 18){
            System.out.println("You Need Parent Consent");

        }
    }

}
