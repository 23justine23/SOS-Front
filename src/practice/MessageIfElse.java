package practice;


import java.util.Scanner;

public class MessageIfElse {
    public static void main(String[] args) {

        Scanner scanner =  new Scanner(System.in);

        System.out.print("Enter message: ");
        String message = scanner.nextLine();

        if(message.startsWith("Tom") && message.endsWith("int") && message.length() == 10){
            System.out.println("All Goods");
        }
        else{
            System.out.println("Too Bad");
        }



    }
}