package practice;

import java.text.NumberFormat;
import java.util.Scanner;

public class MortgageCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        final int MONTHS_PER_YEAR = 12;
        double mortgage = 0;

        System.out.print("Principal: ");
        double principal = scanner.nextDouble();

        System.out.print("Annual Interest Rate: ");
        double annualInterestRate = scanner.nextDouble();
        double monthlyInterestRate = annualInterestRate/ MONTHS_PER_YEAR/100;

        System.out.print("Period (Years): ");
        double periodInYears= scanner.nextInt();
        double periodInMonths = periodInYears * MONTHS_PER_YEAR;

        mortgage = principal*
                   (monthlyInterestRate * Math.pow(1 + monthlyInterestRate,periodInMonths) ) /
                   (Math.pow(1+ monthlyInterestRate,periodInMonths) - 1 );

        System.out.println("Mortgage: " + currency.format(mortgage));
    }
}
