/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.householdenergytracker;

/**
 *
 * @author Lenovo
 */
public class CoolingAppliance extends Appliance{
    private double efficiencyFactor;
    
    public CoolingAppliance(String n, double pR, double hU, double eF){
        // pass the name, powerRating and hoursUsed straight to the Appliance parent constructor
        super(n, pR, hU);
        setEfficiencyFactor(eF);
    }
    
    @Override
    // polymorphism: overriding parent's generic method with specific formula for cooling appliances
    public double calculateEnergyConsumption(){
        double baseCalculation = (getPowerRating() * getHoursUsed()) / 1000.0;
        double finalCalculation = baseCalculation * efficiencyFactor;
        setEnergyConsumed(finalCalculation);
        
        return finalCalculation;
    }
    
    
    public double getEfficiencyFactor(){
        return efficiencyFactor;
    }
    
    
    public void setEfficiencyFactor(double efficiencyFactor){
        if (efficiencyFactor <= 0){
            throw new IllegalArgumentException("Efficiency factor must be greater than zero.");
        }
        this.efficiencyFactor = efficiencyFactor;
    }
            
}
