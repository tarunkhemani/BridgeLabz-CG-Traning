package CapG_training.Day5;

import java.util.Scanner;

public class TerrainMapProblem {
    /*3. Terrain Map Saddle-Point Lookout Spotter
Scenario
Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point
that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
Dual Condition: Cell must be minimum in its row and maximum in its column.
Output: Print the value and 1-based row/column position.
Problem Requirement
Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
Sample Input
Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
Sample Output
Saddle Point: 15 at (Row 3, Col 1)*/

    public void saddle(int[][] grid){

        for(int i=0;i<grid.length;i++){
            int min=Integer.MAX_VALUE;
            int checkcol=-1;
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]<min){
                    min=grid[i][j];
                    checkcol=j;
                }
            }
            int max=Integer.MIN_VALUE;
            for(int k=0;k< grid.length;k++){
                if(grid[k][checkcol]>max){
                    max=grid[k][checkcol];
                }
            }
            if(min==max){
                System.out.println(grid[i][checkcol]);
                System.out.println("Row: "+ i);
                System.out.println("Col: "+ checkcol);
                return;
            }

        }

    }


    public static void main(String[] args) {

        // first idea is , to find minimum in each row and then check its row

        Scanner sc= new Scanner(System.in);
        int row=sc.nextInt();
        int col=sc.nextInt();

        int[][] grid=new int[row][col];

        for(int i=0;i<row;i++){
            for (int j=0;j<col;j++){
                grid[i][j]= sc.nextInt();
            }
        }

        TerrainMapProblem obj=new TerrainMapProblem();
        obj.saddle(grid);

    }
}
