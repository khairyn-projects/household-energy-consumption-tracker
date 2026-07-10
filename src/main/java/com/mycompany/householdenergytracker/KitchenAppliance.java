/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.householdenergytracker;

/**
 *
 * @author Lenovo
 */
public class KitchenAppliance extends Appliance{
    private boolean isStandbyMode;
    
    public KitchenAppliance(String n, double pR, double hU, boolean iSM){
        super(n, pR, hU);
        isStandbyMode = iSM;
    }
    
    @Override
    public double calculateEnergyConsumption(){
        double finalCalculation = (getPowerRating() * getHoursUsed()) / 1000.0;
        
        if (this.isStandbyMode){
            // if appliance is on standby mode, add small rate of energy (0.05 kWh)
            finalCalculation += 0.05;
        }
        
        setEnergyConsumed(finalCalculation);
        
        return finalCalculation;
    }
    
    public boolean getIsStandbyMode(){
        return isStandbyMode;
    }
    
    public void setIsStandbyMode(boolean isStandbyMode){
        this.isStandbyMode = isStandbyMode;
    }
}
