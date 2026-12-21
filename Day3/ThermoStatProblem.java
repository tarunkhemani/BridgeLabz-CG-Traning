package CapG_training.Day3;

import java.util.Scanner;

public class ThermoStatProblem {
    /*9. Smart Thermostat Seasonal Energy Mode Selector
Scenario
At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and
current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool',
<23 C triggers 'Fan Only'. In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
Determine the active mode for Summer at 26 C and display recommended target temperature.
Season Choice: Branch cleanly on 'S' vs 'W'.
Temp Thresholds: Apply matching cooling/heating bands and display active mode.
Problem Requirement
Select the thermostat operating mode from season letter and indoor temperature.
Sample Input
Season: 'S' (Summer) | Room Temp: 26 C
Sample Output
Season: Summer | Temp: 26 C -> Mode: Eco Cool*/

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        String season=sc.next();
        int temp=sc.nextInt();

        if(season.equals("S")){
            System.out.println("Summer");
            if(temp>28) System.out.println("High Cool");
            else if(temp>=23) System.out.println("Eco Cool"); // always true for less than 28
            else System.out.println("Fan Only");
        }else{
            System.out.println("W");
            if(temp<16) System.out.println("High Heat");
            else if(temp<=22) System.out.println("Eco Heat");
            else System.out.println("Fan Only");
        }

    }
}
