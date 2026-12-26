package CapG_training.Day6;

import java.util.Scanner;

public class StockPriceProblem {
    /*7. Stock Price Single Buy-Then-Sell Best Profit
Scenario
Investor Neha reviews daily share prices across 6 trading days ([70, 15, 50, 30, 65, 40]).
She may buy on one day and sell strictly on a later day to earn the largest single-trade profit possible
(or 0 if prices only drop).
Track the lowest buying price seen so far as you step forward and compare
today's potential sale profit against the best seen.
1. Buy Before Sell: Always update minimum price seen strictly up to today.
2. Output: Print best profit and buy/sell prices.
Problem Requirement
Find the maximum profit from one buy followed by one later sell across 6 daily prices.
Sample Input


Daily Prices (Rs): [70, 15, 50, 30, 65, 40]
Sample Output


Best Trade Profit: Rs 50 (Buy @ Rs 15, Sell @ Rs 65)*/

    public static void main(String[] args) {

        // DP on Stock problem

        // just maintain a minimum price till now, and then see how much we are making

        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        //int[] dp=new int[n];

        int maxProfit=0;
        int minPrice=arr[0];

        for(int ele: arr){

            maxProfit=Math.max(maxProfit, ele-minPrice);
            if(ele<minPrice) {
                minPrice = ele;
            }
        }

        System.out.println(maxProfit);



    }


}
