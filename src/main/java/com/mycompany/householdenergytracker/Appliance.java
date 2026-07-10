/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.householdenergytracker;

/**
 *
 * @author Lenovo
 */
public class Appliance {
    private String name;
    private double powerRating; // in Watts
    private double hoursUsed;
    private double energyConsumed; // in kWh
    
    public Appliance(String n, double pR, double hU){
        setName(n);
        setPowerRating(pR);
        setHoursUsed(hU);
    }
    
    // polymorphic method to be overridden by subclasses
    public double calculateEnergyConsumption(){
        
        this.energyConsumed = (this.powerRating * this.hoursUsed) / 1000.0;
        return this.energyConsumed;  
    }
    
    public String getName(){
        return name;
    }
    
    public void setName(String name){
        if (name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Appliance name cannot be empty.");
        }
        this.name = name;
    }
    
    public double getPowerRating(){
        return powerRating;
    }
    
    public void setPowerRating(double powerRating){
        if (powerRating < 0){
            throw new IllegalArgumentException("Power rating cannot be negative.");
        }
        this.powerRating = powerRating;
    }
    
    public double getHoursUsed(){
        return hoursUsed;
    }
    
    public void setHoursUsed(double hoursUsed){ 
        if (hoursUsed < 0){
            throw new IllegalArgumentException("Hours used cannot be negative.");
        }
        this.hoursUsed = hoursUsed;
    }
    
    public double getEnergyConsumed(){
        return energyConsumed;
    }
    
    public void setEnergyConsumed(double energyConsumed){
        if (energyConsumed <0){
            throw new IllegalArgumentException("Energy consumed cannot be negative.");
        }
        this.energyConsumed = energyConsumed;
    }
    
    public void displayInfo(){
        System.out.println("Appliance Name: " + name);
        System.out.println("Power Rating: " + powerRating + " W");
        System.out.println("Hours Used: " + hoursUsed + " hours");
        System.out.printf("Energy Consumption: %.2f kWh\n", calculateEnergyConsumption());
        System.out.println("------------------------------");
    }
}
