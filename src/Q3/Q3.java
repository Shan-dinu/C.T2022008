package Q3;

import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String first = sc.nextLine();

        System.out.print("Enter middle name: ");
        String middle = sc.nextLine();

        System.out.print("Enter last name: ");
        String last = sc.nextLine();

        // middle initial
        char midInitial = middle.charAt(0);

        System.out.println(first + " " + midInitial + ". " + last);
    }
}