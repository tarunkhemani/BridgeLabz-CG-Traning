package CapG_training.Day1;

import java.util.Scanner;
/*3. Calendar Next-Day Date Rollover Calculator
Scenario
Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.
Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.
Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February.
Year Rollover: December 31 moves to 01-01 of (year + 1).
Problem Requirement
Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.
Sample Input
Current Date: 28-02-2024
Sample Output
Next Date: 29-02-2024*/

public class CalenderProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Current Date: ");
        String date = sc.nextLine();

        String[] parts = date.split("-");

        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        int daysInMonth;

        if (month == 2) {
            if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
                daysInMonth = 29;
            } else {
                daysInMonth = 28;
            }
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        } else {
            daysInMonth = 31;
        }

        day++;

        if (day > daysInMonth) {
            day = 1;
            month++;
        }

        if (month > 12) {
            month = 1;
            year++;
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n", day, month, year);

    }
}