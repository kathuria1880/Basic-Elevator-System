package Elevator;

import java.util.Scanner;

public class ElevatorSystem {

    public static void main(String[] args) {

        Elevator elevator = new Elevator();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter No. of Floors: ");
        int floors = sc.nextInt();

        // ✅ LOOP ADDED HERE
        while (true) {

            System.out.println("\n1. Add Request");
            System.out.println("2. Move Elevator");
            System.out.println("3. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter Floor Number (0-" + (floors - 1) + "):");
                    int floor = sc.nextInt();

                    // ✅ FIXED CONDITION
                    if (floor >= 0 && floor < floors) {
                        elevator.addRequest(new Request(floor));
                        System.out.println("Request added for floor " + floor);
                    }
                    else {
                        System.out.println("Invalid Floor");
                    }
                    break;

                case 2:
                    if (elevator.hasRequest()) {
                        elevator.move();
                    }
                    else {
                        System.out.println("No Move Pending");
                    }
                    break;

                case 3:
                    System.out.println("Exiting ...");
                    return; // exits program

                default:
                    System.out.println("Invalid Choice !");
            }
        }
    }
}