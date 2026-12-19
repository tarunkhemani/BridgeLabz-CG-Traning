package CapG_training.Day2;

import java.util.Scanner;

/*7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
Scenario
At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.
Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.
Problem Requirement
Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.
Sample Input
Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
Sample Output
Nightly Rate : Rs 5850.00 3-Night Total: Rs 17550.00*/

public class RoomBooking {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String room=sc.next();
        int nights=sc.nextInt();
        String peakseason=sc.next();
        String weekend=sc.next();
        String breakfast=sc.next();

        int base=0;

        switch (room){
            case "S":
                base=2500;
                break;
            case "D":
                base=4000;
                break;
            case "U":
                base=7000;
                break;
            default:
                System.out.println("Invalid");
                return;

        }

        if(peakseason.equals("Yes")){
            base+=base*(0.25);
        }
        if(weekend.equals("Yes")){
            base+=500;
        }
        if(breakfast.equals("Yes")){
            base+=350;
        }

        System.out.println("Nightly price "+ base);
        System.out.println("Total Price "+ base*nights);
    }
}
