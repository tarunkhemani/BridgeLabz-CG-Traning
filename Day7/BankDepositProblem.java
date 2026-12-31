package CapG_training.Day7;

import java.util.Scanner;

public class BankDepositProblem {

    /*11. Bank Deposit Batch Multi-Rule Filter With Early Abort
Scenario
Auditor Rekha checks a deposit log ([500, 0, 1200, 99999, 300], where 0 = canceled slip to skip
and 99999 = emergency freeze code). Skip canceled 0 slips cleanly, and halt the entire audit immediately
if emergency code 99999 shows up.
Print every counted slip, skipped canceled slips, freeze warning, and total valid cash audited before the freeze.
1. Canceled Skip: Skip 0 entries cleanly.
2. Emergency Halt: Stop processing completely upon seeing 99999.
Problem Requirement
Process deposit amounts while skipping 0 entries and aborting completely on sentinel 99999.
Sample Input


Deposits (Rs): [500, 0, 1200, 99999, 300]
Sample Output



Skipped canceled slip
Emergency freeze triggered!
Audited Valid Total: Rs 1700*/

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        boolean skipped=false;
        boolean emergency=false;

        int total=0;
        for(int ele: arr){
            if(ele==0){
                skipped=true;
            }else if(ele==99999){
                emergency=true;
                break;

            }
            total+=ele;
        }

        if(skipped){
            System.out.println("Skipped canceled slip");
        }
        if(emergency){
            System.out.println("Emergency freeze triggered!");
        }
        System.out.println("Audited Valid Total: Rs "+total);

    }
}
