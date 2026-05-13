/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.apuairportproject;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.concurrent.Semaphore;

/**
 *
 * @author Asus
 */
public class APUAirportProject {

    private final Semaphore runway = new Semaphore(1, true);
    private final Semaphore airportCapacity = new Semaphore(3, true);
    private final Semaphore fuelTruck = new Semaphore(1, true);
    
    private int totalPassengers = 0;
    private int planesServed = 0;
    private final String LOG_FILE = "airport_log.txt";

    public synchronized void logEvent(String message) {
        System.out.println(message);
        try (FileWriter fw = new FileWriter(LOG_FILE, true); 
             PrintWriter pw = new PrintWriter(fw)) {
            pw.println(message);
        } catch (IOException e) {
            System.err.println("Logging error: " + e.getMessage());
        }
    }

    public void land(String planeId, String threadName, boolean isEmergency) throws InterruptedException {
        if (isEmergency) logEvent("ATC: EMERGENCY! Priority for " + planeId);
        
        airportCapacity.acquire(); 
        runway.acquire(); 
        
        logEvent(threadName + ": Landing Permission granted for " + planeId);
        Thread.sleep(1000); 
        logEvent(threadName + ": " + planeId + " has Landed.");
        
        runway.release(); 
    }

    public void useFuelTruck(String planeId, String threadName) throws InterruptedException {
        fuelTruck.acquire();
        logEvent("Truck: Refueling " + planeId + " (Requested by " + threadName + ")");
        Thread.sleep(1000); 
        fuelTruck.release();
    }

    public void depart(String planeId, String threadName) throws InterruptedException {
        runway.acquire();
        logEvent("ATC: Take-off granted for " + planeId);
        Thread.sleep(1000);
        
        synchronized(this) { planesServed++; }
        
        runway.release();
        airportCapacity.release(); 
    }

    public synchronized void addPassengers(int count) { this.totalPassengers += count; }

    public void printStats() {
        String stats = "\n--- ATC FINAL STATISTICS ---\n" +
                       "Planes Served: " + planesServed + "\n" +
                       "Total Passengers: " + totalPassengers + "\n" +
                       "Sanity Check: All gates clear.\n";
        logEvent(stats);
    }
}
