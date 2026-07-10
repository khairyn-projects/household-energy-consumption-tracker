/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.householdenergytracker;

/**
 *
 * @author Lenovo
 */
public class LightAppliance extends Appliance{
    
    // constructor
    public LightAppliance(String n, double pR, double hU){
        // pass the name, powerRating and hoursUsed straight to the Appliance parent constructor
        super(n, pR, hU);
    }
    
    // overriding polymophic method
    @Override
    public double calculateEnergyConsumption(){
        double finalCalculation = (getPowerRating() * getHoursUsed()) / 1000.0;
        setEnergyConsumed(finalCalculation);
        
        return finalCalculation;
    }
}
