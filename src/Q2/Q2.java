package Q2;

import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter centimeters: ");
        double cm = sc.nextDouble();

        double totalInches = cm / 2.54;

        int feet = (int) (totalInches / 12);
        double inches = totalInches % 12;

        System.out.println("Feet: " + feet);
        System.out.println("Inches: " + inches);
    }
}