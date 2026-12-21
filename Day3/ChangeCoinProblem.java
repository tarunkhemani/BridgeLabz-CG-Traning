package CapG_training.Day3;

import java.util.Scanner;

public class ChangeCoinProblem {
    /*13. Exact Change Coin & Note Minimum Breakdown
Scenario
At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins
from Rs 500, 200, 100, 50, 20, 10, 5, 2, and 1.
Compute change owed when a passenger pays Rs 2000 for a Rs 637 ticket and display the count of each note and coin handed back.
Change Owed: Paid amount minus ticket fare.
Greedy Division: Divide and take remainder sequentially from Rs 500 down to Re 1.
Problem Requirement
Calculate exact change from Rs 2000 minus Rs 637 broken into standard Rupee denominations.
Sample Input
Paid: Rs 2000 | Ticket Fare: Rs 637
Sample Output
Change Owed: Rs 1363 500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1*/

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        int paid=sc.nextInt();
        int ticket=sc.nextInt();

        int change=paid-ticket;

        int coin500=0;
        int coin200=0;
        int coin100=0;
        int coin50=0;
        int coin10=0;
        int coin2=0;
        int coin1=0;

        coin500+=change/500;
        change=change%500;
        coin200+=change/200;
        change=change%200;
        coin100+=change/100;
        change=change%100;
        coin50+=change/50;
        change%=50;
        coin10+=change/10;
        change%=10;
        coin2+=change/2;
        coin1=1;

        System.out.println("500x"+coin500);
        System.out.println("200x"+coin200);
        System.out.println("100x"+coin100);
        System.out.println("50x"+coin50);
        System.out.println("10x"+coin10);
        System.out.println("2x"+coin2);
        System.out.println("1x"+1);

    }
}
