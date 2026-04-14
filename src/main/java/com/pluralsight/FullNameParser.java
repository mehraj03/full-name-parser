package com.pluralsight;
import java.util.Scanner;

public class FullNameParser {
    public static void main(String[] args) {

        // create scanner
        Scanner scanner = new Scanner(System.in);

        // ask for full name
        System.out.println(" please enter your name: ");
        String fullName = scanner.nextLine().trim();

        // split the name by space
        String[] nameParts = fullName.split(" ");

        // delcare varibles
        String firstName = "";
        String middleName = "";
        String lastName = "";

        // check how many parts were entered
        if (nameParts.length == 2) {
            // first and last name only
            firstName = nameParts[0];
            middleName = "(none)";
            lastName = nameParts[1];
        } else if (nameParts.length == 3) {
            // first middle and last name
            firstName = nameParts[0];
            middleName = nameParts[1];
            lastName = nameParts[2];
        }

        // display results
        System.out.println("First name: " + firstName);
        System.out.println("Middle name: " + middleName);
        System.out.println("Last name: " + lastName);
    }
}

