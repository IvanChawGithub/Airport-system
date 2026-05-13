/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.apuairportproject;

import java.util.Random;

/**
 *
 * @author Asus
 */
public class APUPlane extends Thread{
    
    private String planeId;
    private APUAirportProject airport;
    private boolean isEmergency;
    private Random rand = new Random();

    public APUPlane(String id, APUAirportProject airport, boolean isEmergency) {
        super("Thread-" + id); // Explicitly naming the thread for the report requirements
        this.planeId = id;
        this.airport = airport;
        this.isEmergency = isEmergency;
    }

    @Override
    public void run() {
        try {
            airport.logEvent(getName() + ": Requesting Landing permission.");
            
            airport.land(planeId, getName(), isEmergency);
            
            airport.logEvent(getName() + ": Docked at Gate. Passengers disembarking.");
            Thread.sleep(1000);
            
            airport.useFuelTruck(planeId, getName());
            
            int passengers = rand.nextInt(50) + 1;
            airport.logEvent(getName() + ": Boarding " + passengers + " passengers.");
            airport.addPassengers(passengers);
            
            airport.logEvent(getName() + ": Requesting Take-off permission.");
            airport.depart(planeId, getName());

        } catch (InterruptedException e) {
            System.err.println(planeId + " simulation interrupted.");
        }
    }
}
