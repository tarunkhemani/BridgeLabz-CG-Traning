package CapG_training.Day5;

import java.util.ArrayList;
import java.util.Scanner;

public class SpiralClockwiseProblem {
    /*1. Spiral Clockwise 3x3 Warehouse Shelf Walk
Scenario
Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin
strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left,
left column bottom-to-top, then the center cell.
Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
2. Output: Print all 9 visited bin numbers in spiral order.
Problem Requirement
Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
Sample Input


3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Sample Output


Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]*/

    public static void main(String[] args) {

        boolean[][] vis= new boolean[3][3];

        ArrayList<Integer> list= new ArrayList<>();

        int[][] grid=new int[3][3];

        Scanner sc=new Scanner(System.in);

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                grid[i][j]= sc.nextInt();
            }
        }

        for(int j=0;j<3;j++){
            if(!vis[0][j]){
                list.add(grid[0][j]);
            }
            vis[0][j]=true;
        }
        for(int i=0;i<3;i++){
            if(!vis[i][2]){
                list.add(grid[i][2]);
            }
            vis[i][2]=true;
        }
        for(int j=0;j<3;j++){
            if(!vis[2][j]){
                list.add(grid[2][j]);
            }
            vis[2][j]=true;
        }
        for(int i=0;i<3;i++){
            if(!vis[i][0]){
                list.add(grid[i][0]);
            }
            vis[i][0]=true;
        }

        System.out.println(list);



    }
}
