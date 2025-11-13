package practice;

import java.util.Scanner;

public class ScannerString {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter lastname: ");
        String firstname = scanner.nextLine();

        System.out.print("Enter firstname: ");
        String lastname = scanner.nextLine();

        System.out.print("Enter middlename: ");
        String middlename = scanner.nextLine();

        System.out.println("\nResult" + "\n" + lastname + "\n" + firstname + "\n" + middlename);

    }
}
