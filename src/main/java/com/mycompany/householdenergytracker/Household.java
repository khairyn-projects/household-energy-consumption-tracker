
package com.mycompany.householdenergytracker;

import java.util.ArrayList;

public class Household {

    private String name;
    private ArrayList<Appliance> appliances;

    public Household(String name) {
        this.name = name;
        this.appliances = new ArrayList<>();
    }

    public void addAppliance(Appliance appliance) {
        appliances.add(appliance);
    }

    public ArrayList<Appliance> getAppliances() {
        return appliances;
    }

    public boolean hasNoAppliances() {
        return appliances.isEmpty();
    }

    public void displayAllAppliances() {
        if (appliances.isEmpty()) {
            System.out.println("No appliances found.");
            return;
        }

        for (Appliance a : appliances) {
            a.displayInfo();
        }
    }

    public double calculateTotalConsumption() {
        double total = 0;

        for (Appliance a : appliances) {
            total += a.calculateEnergyConsumption();
        }

        return total;
    }

    public double calculateAverageConsumption() {
        if (appliances.isEmpty()) {
            return 0;
        }

        return calculateTotalConsumption() / appliances.size();
    }

    public double calculateTotalCost(double rate) {
        return calculateTotalConsumption() * rate;
    }

    public void displayHighConsumptionAppliances(double limit) {
        boolean found = false;

        for (Appliance a : appliances) {
            if (a.calculateEnergyConsumption() >= limit) {
                a.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No high consumption appliances found.");
        }
    }
}
