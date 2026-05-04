package Q10;

import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter loan amount: ");
        double loanAmount = sc.nextDouble();

        System.out.print("Enter annual interest rate: ");
        double annualRate = sc.nextDouble();

        System.out.print("Enter loan period (years): ");
        int years = sc.nextInt();

        double monthlyInterestRate = annualRate / 100.0 / 12;
        int numberOfPayments = years * 12;

        double monthlyPayment =
                (loanAmount * monthlyInterestRate) /
                        (1 - Math.pow(1 / (1 + monthlyInterestRate), numberOfPayments));

        double totalPayment = monthlyPayment * numberOfPayments;

        System.out.println("Monthly Payment = " + monthlyPayment);
        System.out.println("Total Payment = " + totalPayment);
    }
}