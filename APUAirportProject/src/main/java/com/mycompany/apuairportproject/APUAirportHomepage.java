/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.apuairportproject;

import java.util.Scanner;
import java.util.Random;

/**
 *
 * @author Asus
 */
public class APUAirportHomepage {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- ASIA PACIFIC AIRPORT ---");
            System.out.println("1. Run standard simulation (6 planes)");
            System.out.println("2. Run emergency scenario");
            System.out.println("3. Exit page");
            System.out.print("Enter choice: ");

            int choice = input.nextInt();

            if (choice == 1) {
                startSimulation(6, false);
            } else if (choice == 2) {
                startSimulation(6, true);
            } else if (choice == 3) {
                exit = true;
                System.out.println("System shutting down...");
            }
        }
    }

    private static void startSimulation(int numPlanes, boolean hasEmergency) {
        APUAirportProject airport = new APUAirportProject();
        Random rand = new Random();
        
        APUPlane[] planes = new APUPlane[numPlanes + (hasEmergency ? 1 : 0)];

        System.out.println("\nSimulation starting...");

        for (int i = 0; i < numPlanes; i++) {
            planes[i] = new APUPlane("Plane-" + (i + 1), airport, false);
            planes[i].start();
            try { Thread.sleep(rand.nextInt(2000)); } catch (InterruptedException e) {}
        }

        if (hasEmergency) {
            planes[numPlanes] = new APUPlane("Emergency-X", airport, true);
            planes[numPlanes].start();
        }

        for (APUPlane p : planes) {
            try {
                if (p != null) p.join();
            } catch (InterruptedException e) {}
        }

        airport.printStats();
    }
}
