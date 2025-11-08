package org.mossimo;

import java.util.Scanner;

public class Task01_Task02 {

    // Task01
    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else if (year % 4 == 0) {
            return true;
        } else {
            return false;
        }
    }

    // Task02
    public static int checkNumOfDays(int year, int month) {
        if (month < 1 || month > 12) {
            return 0; // if valid
        }

        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12: // month
                return 31; // days in month
            case 4: case 6: case 9: case 11:
                return 30;
            case 2: // february
                if (isLeapYear(year))
                    return 29;
                else
                    return 28;
            default: // invalid
                return 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a year: ");
        int year = sc.nextInt();

        boolean result = isLeapYear(year);
        if (result)
            System.out.printf("\n%d is a leap year!", year);
        else
            System.out.printf("\n%d is not a leap year!", year);


        System.out.println("\n\nEnter a month (1-12): ");
        int month = sc.nextInt();

        int days = checkNumOfDays(year, month);
        if (days == 0)
            System.out.println("\nInvalid month!");
        else
            System.out.printf("\nMonth %d of %d has %d days!%n", month, year, days);
    }
}
