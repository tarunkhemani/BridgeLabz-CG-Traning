package CapG_training.Day3;

import java.util.HashMap;
import java.util.Scanner;

public class AccessRightProblem {
    /*10. Combined Access Rights Checker (View, Edit, Delete)
Scenario
At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit,
and 4 = Delete. For example, permission code 5 combines View (1) and Delete (4).
Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.
1. Flag Weights: View = 1, Edit = 2, Delete = 4.
2. Separate Checks: Report Yes or No for View, Edit, and Delete independently.
Problem Requirement
Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
Sample Input


Permission Code: 5
Sample Output


Code 5 -> View: Yes | Edit: No | Delete: Yes*/

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        boolean view=false;
        boolean edit=false;
        boolean delete=false;

        int code=sc.nextInt();

        if(code<1 || code>7){
            System.out.println("Invalid");
            return;
        }


        while(code>0){
            if(code-4>=0){
                code=code-4;
                delete=true;
            }
            if(code-2>=0){
                code=code-2;
                edit=true;
            }
            if(code-1>=0){
                code=code-1;
                view=true;
            }
        }



        if(view) System.out.println("View");
        if(edit) System.out.println("Edit");
        if(delete) System.out.println("Delete");








    }
}
