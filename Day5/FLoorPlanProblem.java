package CapG_training.Day5;

import java.nio.channels.AcceptPendingException;
import java.util.Scanner;

public class FLoorPlanProblem {
    /*2. Grid 90-Degree Clockwise Floor Plan Rotator
Scenario
Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise
so the top entrance faces right instead.
Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.
Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
Print: Display all 3 rotated rows.
Problem Requirement
Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
Sample Input


Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Sample Output


Rotated 90 Clockwise:
[7, 4, 1]
[8, 5, 2]
[9, 6, 3]*/

//    private int row;
//    private int col;
    private int[][] grid;


    public void rotation(int[][] grid){

        //so we are taking grid as input and then making changes in our own object's grid accordingly
        // just start from last row and make that first column and keep going like this to make it 90 degree rotate

        int row= grid.length;
        int col= grid[0].length;
        int fill=0;
        for(int i=row-1;i>=0;i--){
            for(int j=0;j<col;j++){
                this.grid[j][fill]=grid[i][j];
            }
            fill++;
        }

        for (int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(this.grid[i][j] +" ");
            }
            System.out.println();
        }
    }


    public FLoorPlanProblem(int[][] grid){

        this.grid=new int[grid.length][grid[0].length];
    }

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int row=sc.nextInt();
        int col=sc.nextInt();
        int[][] grid=new int[row][col];

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                grid[i][j]= sc.nextInt();
            }
        }
        FLoorPlanProblem obj=new FLoorPlanProblem(grid);
        obj.rotation(grid);






    }



}
